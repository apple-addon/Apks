.class public final LOh/b;
.super Lzh/l;
.source "MusicApp"

# interfaces
.implements LOh/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LOh/b$c;,
        LOh/b$a;,
        LOh/b$b;
    }
.end annotation


# static fields
.field public static final d:LOh/b$b;

.field public static final e:LOh/i;

.field public static final f:I

.field public static final g:LOh/b$c;


# instance fields
.field public final c:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LOh/b$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, "rx3.computation-threads"

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v1, v2}, Ljava/lang/Integer;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-lez v1, :cond_1

    .line 21
    .line 22
    if-le v1, v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v0, v1

    .line 26
    :cond_1
    :goto_0
    sput v0, LOh/b;->f:I

    .line 27
    .line 28
    new-instance v0, LOh/b$c;

    .line 29
    .line 30
    new-instance v1, LOh/i;

    .line 31
    .line 32
    const-string v3, "RxComputationShutdown"

    .line 33
    .line 34
    invoke-direct {v1, v3}, LOh/i;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {v0, v1}, LOh/h;-><init>(LOh/i;)V

    .line 38
    .line 39
    .line 40
    sput-object v0, LOh/b;->g:LOh/b$c;

    .line 41
    .line 42
    invoke-virtual {v0}, LOh/h;->dispose()V

    .line 43
    .line 44
    .line 45
    const-string v0, "rx3.computation-priority"

    .line 46
    .line 47
    const/4 v1, 0x5

    .line 48
    invoke-static {v0, v1}, Ljava/lang/Integer;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    const/16 v1, 0xa

    .line 57
    .line 58
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    const/4 v1, 0x1

    .line 63
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    new-instance v3, LOh/i;

    .line 68
    .line 69
    const-string v4, "RxComputationThreadPool"

    .line 70
    .line 71
    invoke-direct {v3, v4, v0, v1}, LOh/i;-><init>(Ljava/lang/String;IZ)V

    .line 72
    .line 73
    .line 74
    sput-object v3, LOh/b;->e:LOh/i;

    .line 75
    .line 76
    new-instance v0, LOh/b$b;

    .line 77
    .line 78
    invoke-direct {v0, v2, v3}, LOh/b$b;-><init>(ILOh/i;)V

    .line 79
    .line 80
    .line 81
    sput-object v0, LOh/b;->d:LOh/b$b;

    .line 82
    .line 83
    iget-object v0, v0, LOh/b$b;->b:[LOh/b$c;

    .line 84
    .line 85
    array-length v1, v0

    .line 86
    :goto_1
    if-ge v2, v1, :cond_2

    .line 87
    .line 88
    aget-object v3, v0, v2

    .line 89
    .line 90
    invoke-virtual {v3}, LOh/h;->dispose()V

    .line 91
    .line 92
    .line 93
    add-int/lit8 v2, v2, 0x1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lzh/l;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LOh/b;->e:LOh/i;

    .line 5
    .line 6
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    sget-object v2, LOh/b;->d:LOh/b$b;

    .line 9
    .line 10
    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v1, p0, LOh/b;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    new-instance v1, LOh/b$b;

    .line 16
    .line 17
    sget v3, LOh/b;->f:I

    .line 18
    .line 19
    invoke-direct {v1, v3, v0}, LOh/b$b;-><init>(ILOh/i;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, LOh/b;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eq v0, v2, :cond_0

    .line 36
    .line 37
    iget-object p0, v1, LOh/b$b;->b:[LOh/b$c;

    .line 38
    .line 39
    array-length v0, p0

    .line 40
    const/4 v1, 0x0

    .line 41
    :goto_0
    if-ge v1, v0, :cond_2

    .line 42
    .line 43
    aget-object v2, p0, v1

    .line 44
    .line 45
    invoke-virtual {v2}, LOh/h;->dispose()V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    :goto_1
    return-void
.end method


# virtual methods
.method public final a(ILLh/c$b;)V
    .locals 1

    .line 1
    const-string v0, "number > 0 required"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/librarypin/j;->i(ILjava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LOh/b;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, LOh/b$b;

    .line 13
    .line 14
    invoke-virtual {p0, p1, p2}, LOh/b$b;->a(ILLh/c$b;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final b()Lzh/l$b;
    .locals 1

    .line 1
    new-instance v0, LOh/b$a;

    .line 2
    .line 3
    iget-object p0, p0, LOh/b;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LOh/b$b;

    .line 10
    .line 11
    invoke-virtual {p0}, LOh/b$b;->b()LOh/b$c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-direct {v0, p0}, LOh/b$a;-><init>(LOh/b$c;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;
    .locals 0

    .line 1
    sget-object p2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    iget-object p0, p0, LOh/b;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LOh/b$b;

    .line 10
    .line 11
    invoke-virtual {p0}, LOh/b$b;->b()LOh/b$c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    new-instance p2, LOh/k;

    .line 19
    .line 20
    const/4 p3, 0x1

    .line 21
    invoke-direct {p2, p1, p3}, LOh/a;-><init>(Ljava/lang/Runnable;Z)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, LOh/h;->a:Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    .line 25
    .line 26
    :try_start_0
    invoke-virtual {p0, p2}, Ljava/util/concurrent/ScheduledThreadPoolExecutor;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p2, p0}, LOh/a;->a(Ljava/util/concurrent/Future;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    return-object p2

    .line 34
    :catch_0
    move-exception p0

    .line 35
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 39
    .line 40
    return-object p0
.end method

.method public final e(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)LAh/b;
    .locals 7

    .line 1
    iget-object v1, p0, LOh/b;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LOh/b$b;

    .line 8
    .line 9
    invoke-virtual {v1}, LOh/b$b;->b()LOh/b$c;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    const-wide/16 v4, 0x0

    .line 17
    .line 18
    cmp-long v6, p4, v4

    .line 19
    .line 20
    iget-object v1, v1, LOh/h;->a:Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    .line 21
    .line 22
    if-gtz v6, :cond_4

    .line 23
    .line 24
    new-instance v6, LOh/e;

    .line 25
    .line 26
    invoke-direct {v6, p1, v1}, LOh/e;-><init>(Ljava/lang/Runnable;Ljava/util/concurrent/ScheduledExecutorService;)V

    .line 27
    .line 28
    .line 29
    cmp-long v0, p2, v4

    .line 30
    .line 31
    if-gtz v0, :cond_0

    .line 32
    .line 33
    :try_start_0
    invoke-virtual {v1, v6}, Ljava/util/concurrent/ScheduledThreadPoolExecutor;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :catch_0
    move-exception v0

    .line 39
    goto :goto_3

    .line 40
    :cond_0
    invoke-virtual {v1, v6, p2, p3, p6}, Ljava/util/concurrent/ScheduledThreadPoolExecutor;->schedule(Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    :goto_0
    iget-object v1, v6, LOh/e;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Ljava/util/concurrent/Future;

    .line 51
    .line 52
    sget-object v3, LOh/e;->f:Ljava/util/concurrent/FutureTask;

    .line 53
    .line 54
    if-ne v2, v3, :cond_2

    .line 55
    .line 56
    iget-object v1, v6, LOh/e;->e:Ljava/lang/Thread;

    .line 57
    .line 58
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-eq v1, v2, :cond_1

    .line 63
    .line 64
    const/4 v1, 0x1

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    const/4 v1, 0x0

    .line 67
    :goto_1
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_2
    invoke-virtual {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_3

    .line 76
    .line 77
    :goto_2
    return-object v6

    .line 78
    :cond_3
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    if-eq v3, v2, :cond_2

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :goto_3
    invoke-static {v0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    sget-object v0, LEh/c;->INSTANCE:LEh/c;

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_4
    move-object v5, v1

    .line 92
    new-instance v1, LOh/j;

    .line 93
    .line 94
    const/4 v6, 0x1

    .line 95
    invoke-direct {v1, p1, v6}, LOh/a;-><init>(Ljava/lang/Runnable;Z)V

    .line 96
    .line 97
    .line 98
    move-wide v2, p2

    .line 99
    move-object v6, p6

    .line 100
    move-object v0, v5

    .line 101
    move-wide v4, p4

    .line 102
    :try_start_1
    invoke-virtual/range {v0 .. v6}, Ljava/util/concurrent/ScheduledThreadPoolExecutor;->scheduleAtFixedRate(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v1, v0}, LOh/a;->a(Ljava/util/concurrent/Future;)V
    :try_end_1
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_1 .. :try_end_1} :catch_1

    .line 107
    .line 108
    .line 109
    return-object v1

    .line 110
    :catch_1
    move-exception v0

    .line 111
    invoke-static {v0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 112
    .line 113
    .line 114
    sget-object v0, LEh/c;->INSTANCE:LEh/c;

    .line 115
    .line 116
    :goto_4
    return-object v0
.end method
