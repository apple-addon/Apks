.class public final LOh/d;
.super Lzh/l;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LOh/d$a;,
        LOh/d$b;,
        LOh/d$c;,
        LOh/d$d;
    }
.end annotation


# instance fields
.field public final c:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LOh/d;->c:Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b()Lzh/l$b;
    .locals 1

    .line 1
    new-instance v0, LOh/d$c;

    .line 2
    .line 3
    iget-object p0, p0, LOh/d;->c:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LOh/d$c;-><init>(Ljava/util/concurrent/Executor;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final c(Ljava/lang/Runnable;)LAh/b;
    .locals 2

    .line 1
    iget-object p0, p0, LOh/d;->c:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    :try_start_0
    instance-of v0, p0, Ljava/util/concurrent/ExecutorService;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LOh/k;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, p1, v1}, LOh/a;-><init>(Ljava/lang/Runnable;Z)V

    .line 11
    .line 12
    .line 13
    check-cast p0, Ljava/util/concurrent/ExecutorService;

    .line 14
    .line 15
    invoke-interface {p0, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {v0, p0}, LOh/a;->a(Ljava/util/concurrent/Future;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    new-instance v0, LOh/d$c$a;

    .line 24
    .line 25
    invoke-direct {v0, p1}, LOh/d$c$a;-><init>(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p0, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    return-object v0

    .line 32
    :catch_0
    move-exception p0

    .line 33
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 37
    .line 38
    return-object p0
.end method

.method public final d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;
    .locals 2

    .line 1
    sget-object p2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    iget-object p3, p0, LOh/d;->c:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    instance-of p4, p3, Ljava/util/concurrent/ScheduledExecutorService;

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    if-eqz p4, :cond_0

    .line 10
    .line 11
    :try_start_0
    new-instance p0, LOh/k;

    .line 12
    .line 13
    const/4 p4, 0x0

    .line 14
    invoke-direct {p0, p1, p4}, LOh/a;-><init>(Ljava/lang/Runnable;Z)V

    .line 15
    .line 16
    .line 17
    check-cast p3, Ljava/util/concurrent/ScheduledExecutorService;

    .line 18
    .line 19
    invoke-interface {p3, p0, v0, v1, p2}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, LOh/a;->a(Ljava/util/concurrent/Future;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    return-object p0

    .line 27
    :catch_0
    move-exception p0

    .line 28
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_0
    new-instance p3, LOh/d$b;

    .line 35
    .line 36
    invoke-direct {p3, p1}, LOh/d$b;-><init>(Ljava/lang/Runnable;)V

    .line 37
    .line 38
    .line 39
    sget-object p1, LOh/d$d;->a:LOh/o;

    .line 40
    .line 41
    new-instance p4, LOh/d$a;

    .line 42
    .line 43
    invoke-direct {p4, p0, p3}, LOh/d$a;-><init>(LOh/d;LOh/d$b;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, p4, v0, v1, p2}, LOh/o;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    iget-object p1, p3, LOh/d$b;->a:LEh/e;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-static {p1, p0}, LEh/b;->n(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 56
    .line 57
    .line 58
    return-object p3
.end method
