.class public final LOh/d$c;
.super Lzh/l$b;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOh/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LOh/d$c$b;,
        LOh/d$c$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:LNh/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNh/a<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field public volatile c:Z

.field public final d:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final e:LAh/a;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LOh/d$c;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    new-instance v0, LAh/a;

    .line 12
    .line 13
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LOh/d$c;->e:LAh/a;

    .line 17
    .line 18
    iput-object p1, p0, LOh/d$c;->a:Ljava/util/concurrent/Executor;

    .line 19
    .line 20
    new-instance p1, LNh/a;

    .line 21
    .line 22
    invoke-direct {p1}, LNh/a;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, LOh/d$c;->b:LNh/a;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Runnable;)LAh/b;
    .locals 1

    .line 1
    iget-boolean v0, p0, LOh/d$c;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, LOh/d$c$a;

    .line 9
    .line 10
    invoke-direct {v0, p1}, LOh/d$c$a;-><init>(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, LOh/d$c;->b:LNh/a;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, LNh/a;->offer(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LOh/d$c;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    :try_start_0
    iget-object p1, p0, LOh/d$c;->a:Ljava/util/concurrent/Executor;

    .line 27
    .line 28
    invoke-interface {p1, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    return-object v0

    .line 32
    :catch_0
    move-exception p1

    .line 33
    const/4 v0, 0x1

    .line 34
    iput-boolean v0, p0, LOh/d$c;->c:Z

    .line 35
    .line 36
    iget-object p0, p0, LOh/d$c;->b:LNh/a;

    .line 37
    .line 38
    invoke-virtual {p0}, LNh/a;->clear()V

    .line 39
    .line 40
    .line 41
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    return-object v0
.end method

.method public final c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;
    .locals 5

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p2, v0

    .line 4
    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LOh/d$c;->b(Ljava/lang/Runnable;)LAh/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-boolean v0, p0, LOh/d$c;->c:Z

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    new-instance v0, LEh/e;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v1, LEh/e;

    .line 25
    .line 26
    invoke-direct {v1, v0}, LEh/e;-><init>(LEh/e;)V

    .line 27
    .line 28
    .line 29
    new-instance v2, LOh/l;

    .line 30
    .line 31
    new-instance v3, LOh/d$c$b;

    .line 32
    .line 33
    invoke-direct {v3, p0, v1, p1}, LOh/d$c$b;-><init>(LOh/d$c;LEh/e;Ljava/lang/Runnable;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, LOh/d$c;->e:LAh/a;

    .line 37
    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-direct {v2, v3, p1, v4}, LOh/l;-><init>(Ljava/lang/Runnable;LAh/c;Z)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, LOh/d$c;->e:LAh/a;

    .line 43
    .line 44
    invoke-virtual {p1, v2}, LAh/a;->c(LAh/b;)Z

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, LOh/d$c;->a:Ljava/util/concurrent/Executor;

    .line 48
    .line 49
    instance-of v3, p1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 50
    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    :try_start_0
    check-cast p1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 54
    .line 55
    invoke-interface {p1, v2, p2, p3, p4}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v2, p1}, LOh/l;->a(Ljava/util/concurrent/Future;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catch_0
    move-exception p1

    .line 64
    const/4 p2, 0x1

    .line 65
    iput-boolean p2, p0, LOh/d$c;->c:Z

    .line 66
    .line 67
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 71
    .line 72
    return-object p0

    .line 73
    :cond_2
    sget-object p0, LOh/d$d;->a:LOh/o;

    .line 74
    .line 75
    invoke-virtual {p0, v2, p2, p3, p4}, LOh/o;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    new-instance p1, LOh/c;

    .line 80
    .line 81
    invoke-direct {p1, p0}, LOh/c;-><init>(LAh/b;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2, p1}, LOh/l;->a(Ljava/util/concurrent/Future;)V

    .line 85
    .line 86
    .line 87
    :goto_0
    invoke-static {v0, v2}, LEh/b;->n(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 88
    .line 89
    .line 90
    return-object v1
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LOh/d$c;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LOh/d$c;->c:Z

    .line 7
    .line 8
    iget-object v0, p0, LOh/d$c;->e:LAh/a;

    .line 9
    .line 10
    invoke-virtual {v0}, LAh/a;->dispose()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LOh/d$c;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, LOh/d$c;->b:LNh/a;

    .line 22
    .line 23
    invoke-virtual {p0}, LNh/a;->clear()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LOh/d$c;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LOh/d$c;->b:LNh/a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    :cond_0
    iget-boolean v2, p0, LOh/d$c;->c:Z

    .line 5
    .line 6
    if-eqz v2, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0}, LNh/a;->clear()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    invoke-virtual {v0}, LNh/a;->poll()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Ljava/lang/Runnable;

    .line 17
    .line 18
    if-nez v2, :cond_3

    .line 19
    .line 20
    iget-boolean v2, p0, LOh/d$c;->c:Z

    .line 21
    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, LNh/a;->clear()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_2
    iget-object v2, p0, LOh/d$c;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 29
    .line 30
    neg-int v1, v1

    .line 31
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    return-void

    .line 38
    :cond_3
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    .line 39
    .line 40
    .line 41
    iget-boolean v2, p0, LOh/d$c;->c:Z

    .line 42
    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    invoke-virtual {v0}, LNh/a;->clear()V

    .line 46
    .line 47
    .line 48
    return-void
.end method
