.class public Lcom/apple/android/music/player/bookkeeper/BookKeeperSyncWorker;
.super Landroidx/work/Worker;
.source "MusicApp"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final doWork()Landroidx/work/c$a;
    .locals 3

    .line 1
    new-instance v0, LU9/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/work/c;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, LU9/d;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, v0, LU9/d;->c:LU9/a;

    .line 11
    .line 12
    invoke-virtual {p0}, LU9/a;->b()J

    .line 13
    .line 14
    .line 15
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    new-instance p0, LU9/c;

    .line 23
    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    iget-object v2, v0, LU9/d;->a:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {v2}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_0

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getBookkeeperSyncUrl()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    new-instance v1, LU9/d$b;

    .line 52
    .line 53
    iget-object v2, v0, LU9/d;->c:LU9/a;

    .line 54
    .line 55
    invoke-direct {v1, v0, v2, p0}, LU9/d$b;-><init>(LU9/d;LU9/a;LU9/c;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, v0, LU9/d;->b:Ljava/util/concurrent/ExecutorService;

    .line 59
    .line 60
    invoke-interface {p0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 61
    .line 62
    .line 63
    :cond_0
    new-instance p0, Landroidx/work/c$a$c;

    .line 64
    .line 65
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V

    .line 66
    .line 67
    .line 68
    return-object p0
.end method
