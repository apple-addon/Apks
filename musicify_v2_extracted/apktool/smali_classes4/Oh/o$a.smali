.class public final LOh/o$a;
.super Lzh/l$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOh/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/ScheduledExecutorService;

.field public final b:LAh/a;

.field public volatile c:Z


# direct methods
.method public constructor <init>(Ljava/util/concurrent/ScheduledExecutorService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LOh/o$a;->a:Ljava/util/concurrent/ScheduledExecutorService;

    .line 5
    .line 6
    new-instance p1, LAh/a;

    .line 7
    .line 8
    invoke-direct {p1}, LAh/a;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LOh/o$a;->b:LAh/a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;
    .locals 3

    .line 1
    iget-boolean v0, p0, LOh/o$a;->c:Z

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
    new-instance v0, LOh/l;

    .line 9
    .line 10
    iget-object v1, p0, LOh/o$a;->b:LAh/a;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-direct {v0, p1, v1, v2}, LOh/l;-><init>(Ljava/lang/Runnable;LAh/c;Z)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LOh/o$a;->b:LAh/a;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LAh/a;->c(LAh/b;)Z

    .line 19
    .line 20
    .line 21
    const-wide/16 v1, 0x0

    .line 22
    .line 23
    cmp-long p1, p2, v1

    .line 24
    .line 25
    if-gtz p1, :cond_1

    .line 26
    .line 27
    :try_start_0
    iget-object p1, p0, LOh/o$a;->a:Ljava/util/concurrent/ScheduledExecutorService;

    .line 28
    .line 29
    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception p1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget-object p1, p0, LOh/o$a;->a:Ljava/util/concurrent/ScheduledExecutorService;

    .line 37
    .line 38
    invoke-interface {p1, v0, p2, p3, p4}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :goto_0
    invoke-virtual {v0, p1}, LOh/l;->a(Ljava/util/concurrent/Future;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    return-object v0

    .line 46
    :goto_1
    invoke-virtual {p0}, LOh/o$a;->dispose()V

    .line 47
    .line 48
    .line 49
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 53
    .line 54
    return-object p0
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LOh/o$a;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LOh/o$a;->c:Z

    .line 7
    .line 8
    iget-object p0, p0, LOh/o$a;->b:LAh/a;

    .line 9
    .line 10
    invoke-virtual {p0}, LAh/a;->dispose()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LOh/o$a;->c:Z

    .line 2
    .line 3
    return p0
.end method
