.class public Lr7/y;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr7/y$l;,
        Lr7/y$j;,
        Lr7/y$k;,
        Lr7/y$m;,
        Lr7/y$p;,
        Lr7/y$o;,
        Lr7/y$n;
    }
.end annotation


# static fields
.field public static final g:Ljava/lang/String; = "NIO"

.field public static h:Lr7/y; = null

.field public static i:Ljava/util/concurrent/ExecutorService; = null

.field public static final j:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Ljava/net/InetAddress;",
            ">;"
        }
    .end annotation
.end field

.field public static k:Ljava/util/concurrent/ExecutorService; = null

.field public static final l:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Lr7/y;",
            ">;"
        }
    .end annotation
.end field

.field public static final m:J = 0x7fffffffffffffffL


# instance fields
.field public a:Lr7/W;

.field public b:Ljava/lang/String;

.field public c:Z

.field public d:I

.field public e:Ljava/util/PriorityQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/PriorityQueue<",
            "Lr7/y$o;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ljava/lang/Thread;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lr7/y;

    .line 2
    .line 3
    invoke-direct {v0}, Lr7/y;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lr7/y;->h:Lr7/y;

    .line 7
    .line 8
    const-string v0, "AsyncServer-worker-"

    .line 9
    .line 10
    invoke-static {v0}, Lr7/y;->W(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lr7/y;->i:Ljava/util/concurrent/ExecutorService;

    .line 15
    .line 16
    new-instance v0, Lr7/y$e;

    .line 17
    .line 18
    invoke-direct {v0}, Lr7/y$e;-><init>()V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lr7/y;->j:Ljava/util/Comparator;

    .line 22
    .line 23
    const-string v0, "AsyncServer-resolver-"

    .line 24
    .line 25
    invoke-static {v0}, Lr7/y;->W(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lr7/y;->k:Ljava/util/concurrent/ExecutorService;

    .line 30
    .line 31
    new-instance v0, Ljava/lang/ThreadLocal;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lr7/y;->l:Ljava/lang/ThreadLocal;

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lr7/y;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lr7/y;->d:I

    .line 5
    new-instance v0, Ljava/util/PriorityQueue;

    const/4 v1, 0x1

    sget-object v2, Lr7/y$p;->a:Lr7/y$p;

    invoke-direct {v0, v1, v2}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    iput-object v0, p0, Lr7/y;->e:Ljava/util/PriorityQueue;

    if-nez p1, :cond_0

    .line 6
    const-string p1, "AsyncServer"

    .line 7
    :cond_0
    iput-object p1, p0, Lr7/y;->b:Ljava/lang/String;

    return-void
.end method

.method public static D()Lr7/y;
    .locals 1

    .line 1
    sget-object v0, Lr7/y;->l:Ljava/lang/ThreadLocal;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lr7/y;

    .line 8
    .line 9
    return-object v0
.end method

.method public static E()Lr7/y;
    .locals 1

    .line 1
    sget-object v0, Lr7/y;->h:Lr7/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic L(Ljava/lang/String;)Ljava/net/InetAddress;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic M(Ljava/net/InetAddress;)Ljava/net/InetAddress;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public static synthetic O([Ljava/net/InetAddress;)Ljava/net/InetAddress;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    aget-object p0, p0, v0

    .line 3
    .line 4
    return-object p0
.end method

.method public static synthetic Q(Ls7/a;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic R(Ljava/lang/Runnable;Ljava/util/concurrent/Semaphore;)V
    .locals 0

    .line 1
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->release()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic S(Lr7/W;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lr7/W;->m()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    :catch_0
    return-void
.end method

.method public static synthetic T(Lr7/W;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lr7/W;->m()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    :catch_0
    return-void
.end method

.method public static V(Lr7/y;Ljava/util/PriorityQueue;)J
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/y;",
            "Ljava/util/PriorityQueue<",
            "Lr7/y$o;",
            ">;)J"
        }
    .end annotation

    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    :goto_0
    monitor-enter p0

    .line 7
    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    invoke-virtual {p1}, Ljava/util/PriorityQueue;->size()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const/4 v5, 0x0

    .line 16
    if-lez v4, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/util/AbstractQueue;->remove()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Lr7/y$o;

    .line 23
    .line 24
    iget-wide v6, v4, Lr7/y$o;->c:J

    .line 25
    .line 26
    cmp-long v8, v6, v2

    .line 27
    .line 28
    if-gtz v8, :cond_0

    .line 29
    .line 30
    move-object v5, v4

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    sub-long/2addr v6, v2

    .line 33
    invoke-virtual {p1, v4}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-wide v0, v6

    .line 37
    goto :goto_1

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_2

    .line 40
    :cond_1
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    if-nez v5, :cond_2

    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    iput p1, p0, Lr7/y;->d:I

    .line 45
    .line 46
    return-wide v0

    .line 47
    :cond_2
    invoke-virtual {v5}, Lr7/y$o;->run()V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    throw p1
.end method

.method public static W(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;
    .locals 8

    .line 1
    new-instance v7, Lr7/y$l;

    .line 2
    .line 3
    invoke-direct {v7, p0}, Lr7/y$l;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 7
    .line 8
    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    new-instance v6, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 11
    .line 12
    invoke-direct {v6}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x4

    .line 17
    const-wide/16 v3, 0xa

    .line 18
    .line 19
    move-object v0, p0

    .line 20
    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public static synthetic a(Lr7/W;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lr7/y;->T(Lr7/W;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Ljava/lang/String;)Ljava/net/InetAddress;
    .locals 0

    .line 1
    invoke-static {p0}, Lr7/y;->L(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lr7/y;Lr7/a;Ljava/nio/channels/DatagramChannel;Ljava/net/SocketAddress;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lr7/y;->K(Lr7/a;Ljava/nio/channels/DatagramChannel;Ljava/net/SocketAddress;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ljava/lang/Runnable;Ljava/util/concurrent/Semaphore;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lr7/y;->R(Ljava/lang/Runnable;Ljava/util/concurrent/Semaphore;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static d0(Landroid/os/Handler;Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    new-instance v0, Lr7/y$n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lr7/y$n;-><init>(Lr7/y$a;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Lr7/a0;->b(Ljava/lang/Thread;)Lr7/a0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iput-object v1, v0, Lr7/y$n;->c:Lr7/a0;

    .line 20
    .line 21
    iput-object p0, v0, Lr7/y$n;->d:Landroid/os/Handler;

    .line 22
    .line 23
    iput-object p1, v0, Lr7/y$n;->b:Ljava/lang/Runnable;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Lr7/a0;->a(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    iget-object p0, v1, Lr7/a0;->b:Ljava/util/concurrent/Semaphore;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/util/concurrent/Semaphore;->release()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public static synthetic e(Lr7/y;Ls7/i;IZLu7/Y;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lr7/y;->N(Ls7/i;IZLu7/Y;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lr7/W;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lr7/y;->S(Lr7/W;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Ljava/net/InetAddress;)Ljava/net/InetAddress;
    .locals 0

    .line 1
    invoke-static {p0}, Lr7/y;->M(Ljava/net/InetAddress;)Ljava/net/InetAddress;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h([Ljava/net/InetAddress;)Ljava/net/InetAddress;
    .locals 0

    .line 1
    invoke-static {p0}, Lr7/y;->O([Ljava/net/InetAddress;)Ljava/net/InetAddress;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Ls7/a;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lr7/y;->Q(Ls7/a;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static i0(Lr7/y;Lr7/W;Ljava/util/PriorityQueue;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/y;",
            "Lr7/W;",
            "Ljava/util/PriorityQueue<",
            "Lr7/y$o;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    :goto_0
    :try_start_0
    invoke-static {p0, p1, p2}, Lr7/y;->j0(Lr7/y;Lr7/W;Ljava/util/PriorityQueue;)V
    :try_end_0
    .catch Lr7/y$j; {:try_start_0 .. :try_end_0} :catch_0

    .line 3
    .line 4
    .line 5
    goto :goto_1

    .line 6
    :catch_0
    move-exception v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    instance-of v2, v2, Ljava/nio/channels/ClosedSelectorException;

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    const-string v2, "NIO"

    .line 16
    .line 17
    const-string v3, "Selector exception, shutting down"

    .line 18
    .line 19
    invoke-static {v2, v3, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 20
    .line 21
    .line 22
    :cond_0
    new-array v1, v0, [Ljava/io/Closeable;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    aput-object p1, v1, v2

    .line 26
    .line 27
    invoke-static {v1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 28
    .line 29
    .line 30
    :goto_1
    monitor-enter p0

    .line 31
    :try_start_1
    invoke-virtual {p1}, Lr7/W;->isOpen()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1}, Lr7/W;->e()Ljava/util/Set;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-gtz v1, :cond_1

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/util/PriorityQueue;->size()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-lez v1, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto :goto_3

    .line 56
    :cond_1
    :goto_2
    monitor-exit p0

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-static {p1}, Lr7/y;->k0(Lr7/W;)V

    .line 59
    .line 60
    .line 61
    iget-object p2, p0, Lr7/y;->a:Lr7/W;

    .line 62
    .line 63
    if-ne p2, p1, :cond_3

    .line 64
    .line 65
    new-instance p1, Ljava/util/PriorityQueue;

    .line 66
    .line 67
    sget-object p2, Lr7/y$p;->a:Lr7/y$p;

    .line 68
    .line 69
    invoke-direct {p1, v0, p2}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, Lr7/y;->e:Ljava/util/PriorityQueue;

    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    iput-object p1, p0, Lr7/y;->a:Lr7/W;

    .line 76
    .line 77
    iput-object p1, p0, Lr7/y;->f:Ljava/lang/Thread;

    .line 78
    .line 79
    :cond_3
    monitor-exit p0

    .line 80
    return-void

    .line 81
    :goto_3
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 82
    throw p1
.end method

.method public static synthetic j(Lr7/y;Lr7/a;Ljava/net/InetAddress;IZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lr7/y;->P(Lr7/a;Ljava/net/InetAddress;IZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static j0(Lr7/y;Lr7/W;Ljava/util/PriorityQueue;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/y;",
            "Lr7/W;",
            "Ljava/util/PriorityQueue<",
            "Lr7/y$o;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lr7/y$j;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p0, p2}, Lr7/y;->V(Lr7/y;Ljava/util/PriorityQueue;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    :try_start_0
    monitor-enter p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    :try_start_1
    invoke-virtual {p1}, Lr7/W;->i()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-wide v4, 0x7fffffffffffffffL

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    if-nez p2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Lr7/W;->e()Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-interface {p2}, Ljava/util/Set;->size()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-nez p2, :cond_0

    .line 28
    .line 29
    cmp-long p2, v2, v4

    .line 30
    .line 31
    if-nez p2, :cond_0

    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto/16 :goto_4

    .line 37
    .line 38
    :cond_0
    const/4 p2, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 p2, 0x0

    .line 41
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    if-eqz p2, :cond_3

    .line 43
    .line 44
    cmp-long p2, v2, v4

    .line 45
    .line 46
    if-nez p2, :cond_2

    .line 47
    .line 48
    :try_start_2
    invoke-virtual {p1}, Lr7/W;->f()V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catch_0
    move-exception p0

    .line 53
    goto/16 :goto_5

    .line 54
    .line 55
    :cond_2
    invoke-virtual {p1, v2, v3}, Lr7/W;->g(J)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 56
    .line 57
    .line 58
    :cond_3
    :goto_1
    invoke-virtual {p1}, Lr7/W;->j()Ljava/util/Set;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    :cond_4
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_a

    .line 71
    .line 72
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    check-cast v3, Ljava/nio/channels/SelectionKey;

    .line 77
    .line 78
    :try_start_3
    invoke-virtual {v3}, Ljava/nio/channels/SelectionKey;->isAcceptable()Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    const/4 v5, 0x0

    .line 83
    if-eqz v4, :cond_6

    .line 84
    .line 85
    invoke-virtual {v3}, Ljava/nio/channels/SelectionKey;->channel()Ljava/nio/channels/SelectableChannel;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    check-cast v4, Ljava/nio/channels/ServerSocketChannel;
    :try_end_3
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_3 .. :try_end_3} :catch_3

    .line 90
    .line 91
    :try_start_4
    invoke-virtual {v4}, Ljava/nio/channels/ServerSocketChannel;->accept()Ljava/nio/channels/SocketChannel;

    .line 92
    .line 93
    .line 94
    move-result-object v4
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_4 .. :try_end_4} :catch_3

    .line 95
    if-nez v4, :cond_5

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_5
    :try_start_5
    invoke-virtual {v4, v1}, Ljava/nio/channels/SelectableChannel;->configureBlocking(Z)Ljava/nio/channels/SelectableChannel;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Lr7/W;->c()Ljava/nio/channels/Selector;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    invoke-virtual {v4, v6, v0}, Ljava/nio/channels/SelectableChannel;->register(Ljava/nio/channels/Selector;I)Ljava/nio/channels/SelectionKey;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    invoke-virtual {v3}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    check-cast v3, Ls7/e;

    .line 114
    .line 115
    new-instance v6, Lr7/b;

    .line 116
    .line 117
    invoke-direct {v6}, Lr7/b;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v4}, Ljava/nio/channels/SocketChannel;->socket()Ljava/net/Socket;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    invoke-virtual {v7}, Ljava/net/Socket;->getRemoteSocketAddress()Ljava/net/SocketAddress;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    check-cast v7, Ljava/net/InetSocketAddress;

    .line 129
    .line 130
    invoke-virtual {v6, v4, v7}, Lr7/b;->f(Ljava/nio/channels/SocketChannel;Ljava/net/InetSocketAddress;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v6, p0, v5}, Lr7/b;->O(Lr7/y;Ljava/nio/channels/SelectionKey;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v5, v6}, Ljava/nio/channels/SelectionKey;->attach(Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    invoke-interface {v3, v6}, Ls7/e;->I(Lr7/A;)V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_5 .. :try_end_5} :catch_3

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :catch_1
    move-object v3, v5

    .line 144
    move-object v5, v4

    .line 145
    goto :goto_3

    .line 146
    :catch_2
    move-object v3, v5

    .line 147
    :goto_3
    :try_start_6
    new-array v4, v0, [Ljava/io/Closeable;

    .line 148
    .line 149
    aput-object v5, v4, v1

    .line 150
    .line 151
    invoke-static {v4}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 152
    .line 153
    .line 154
    if-eqz v3, :cond_4

    .line 155
    .line 156
    invoke-virtual {v3}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :catch_3
    nop

    .line 161
    goto :goto_2

    .line 162
    :cond_6
    invoke-virtual {v3}, Ljava/nio/channels/SelectionKey;->isReadable()Z

    .line 163
    .line 164
    .line 165
    move-result v4

    .line 166
    if-eqz v4, :cond_7

    .line 167
    .line 168
    invoke-virtual {v3}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    check-cast v3, Lr7/b;

    .line 173
    .line 174
    invoke-virtual {v3}, Lr7/b;->H()I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    invoke-virtual {p0, v3}, Lr7/y;->X(I)V

    .line 179
    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_7
    invoke-virtual {v3}, Ljava/nio/channels/SelectionKey;->isWritable()Z

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    if-eqz v4, :cond_8

    .line 187
    .line 188
    invoke-virtual {v3}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    check-cast v3, Lr7/b;

    .line 193
    .line 194
    invoke-virtual {v3}, Lr7/b;->G()V

    .line 195
    .line 196
    .line 197
    goto/16 :goto_2

    .line 198
    .line 199
    :cond_8
    invoke-virtual {v3}, Ljava/nio/channels/SelectionKey;->isConnectable()Z

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    if-eqz v4, :cond_9

    .line 204
    .line 205
    invoke-virtual {v3}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    check-cast v4, Lr7/y$k;

    .line 210
    .line 211
    invoke-virtual {v3}, Ljava/nio/channels/SelectionKey;->channel()Ljava/nio/channels/SelectableChannel;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    check-cast v6, Ljava/nio/channels/SocketChannel;

    .line 216
    .line 217
    invoke-virtual {v3, v0}, Ljava/nio/channels/SelectionKey;->interestOps(I)Ljava/nio/channels/SelectionKey;
    :try_end_6
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_6 .. :try_end_6} :catch_3

    .line 218
    .line 219
    .line 220
    :try_start_7
    invoke-virtual {v6}, Ljava/nio/channels/SocketChannel;->finishConnect()Z

    .line 221
    .line 222
    .line 223
    new-instance v7, Lr7/b;

    .line 224
    .line 225
    invoke-direct {v7}, Lr7/b;-><init>()V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v7, p0, v3}, Lr7/b;->O(Lr7/y;Ljava/nio/channels/SelectionKey;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v6}, Ljava/nio/channels/SocketChannel;->socket()Ljava/net/Socket;

    .line 232
    .line 233
    .line 234
    move-result-object v8

    .line 235
    invoke-virtual {v8}, Ljava/net/Socket;->getRemoteSocketAddress()Ljava/net/SocketAddress;

    .line 236
    .line 237
    .line 238
    move-result-object v8

    .line 239
    check-cast v8, Ljava/net/InetSocketAddress;

    .line 240
    .line 241
    invoke-virtual {v7, v6, v8}, Lr7/b;->f(Ljava/nio/channels/SocketChannel;Ljava/net/InetSocketAddress;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v3, v7}, Ljava/nio/channels/SelectionKey;->attach(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_7 .. :try_end_7} :catch_3

    .line 245
    .line 246
    .line 247
    :try_start_8
    invoke-virtual {v4, v7}, Lu7/Y;->R(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v3

    .line 251
    if-eqz v3, :cond_4

    .line 252
    .line 253
    iget-object v3, v4, Lr7/y$k;->l:Ls7/b;

    .line 254
    .line 255
    invoke-interface {v3, v5, v7}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 256
    .line 257
    .line 258
    goto/16 :goto_2

    .line 259
    .line 260
    :catch_4
    move-exception v7

    .line 261
    invoke-virtual {v3}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 262
    .line 263
    .line 264
    new-array v3, v0, [Ljava/io/Closeable;

    .line 265
    .line 266
    aput-object v6, v3, v1

    .line 267
    .line 268
    invoke-static {v3}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v4, v7}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    if-eqz v3, :cond_4

    .line 276
    .line 277
    iget-object v3, v4, Lr7/y$k;->l:Ls7/b;

    .line 278
    .line 279
    invoke-interface {v3, v7, v5}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 280
    .line 281
    .line 282
    goto/16 :goto_2

    .line 283
    .line 284
    :cond_9
    const-string v3, "NIO"

    .line 285
    .line 286
    const-string v4, "wtf"

    .line 287
    .line 288
    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 289
    .line 290
    .line 291
    new-instance v3, Ljava/lang/RuntimeException;

    .line 292
    .line 293
    const-string v4, "Unknown key state."

    .line 294
    .line 295
    invoke-direct {v3, v4}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    throw v3
    :try_end_8
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_8 .. :try_end_8} :catch_3

    .line 299
    :cond_a
    invoke-interface {p2}, Ljava/util/Set;->clear()V

    .line 300
    .line 301
    .line 302
    return-void

    .line 303
    :goto_4
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 304
    :try_start_a
    throw p1
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_0

    .line 305
    :goto_5
    new-instance p1, Lr7/y$j;

    .line 306
    .line 307
    invoke-direct {p1, p0}, Lr7/y$j;-><init>(Ljava/lang/Exception;)V

    .line 308
    .line 309
    .line 310
    throw p1
.end method

.method public static synthetic k(Lr7/W;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lr7/y;->k0(Lr7/W;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static k0(Lr7/W;)V
    .locals 2

    .line 1
    invoke-static {p0}, Lr7/y;->l0(Lr7/W;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    new-array v0, v0, [Ljava/io/Closeable;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    aput-object p0, v0, v1

    .line 9
    .line 10
    invoke-static {v0}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic l(Lr7/y;)Lr7/W;
    .locals 0

    .line 1
    iget-object p0, p0, Lr7/y;->a:Lr7/W;

    .line 2
    .line 3
    return-object p0
.end method

.method public static l0(Lr7/W;)V
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lr7/W;->e()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :catch_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/nio/channels/SelectionKey;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    new-array v1, v1, [Ljava/io/Closeable;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->channel()Ljava/nio/channels/SelectableChannel;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const/4 v3, 0x0

    .line 29
    aput-object v2, v1, v3

    .line 30
    .line 31
    invoke-static {v1}, LD7/k;->a([Ljava/io/Closeable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 32
    .line 33
    .line 34
    :try_start_1
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->cancel()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catch_1
    :cond_0
    return-void
.end method

.method public static synthetic m()Ljava/util/Comparator;
    .locals 1

    .line 1
    sget-object v0, Lr7/y;->j:Ljava/util/Comparator;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic n(Lr7/y;Lr7/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/nio/channels/ClosedChannelException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr7/y;->F(Lr7/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o()Ljava/lang/ThreadLocal;
    .locals 1

    .line 1
    sget-object v0, Lr7/y;->l:Ljava/lang/ThreadLocal;

    .line 2
    .line 3
    return-object v0
.end method

.method public static o0(Lr7/W;)V
    .locals 2

    .line 1
    sget-object v0, Lr7/y;->i:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lr7/w;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lr7/w;-><init>(Lr7/W;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic p(Lr7/y;Lr7/W;Ljava/util/PriorityQueue;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lr7/y;->i0(Lr7/y;Lr7/W;Ljava/util/PriorityQueue;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A()Ljava/lang/Thread;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/y;->f:Ljava/lang/Thread;

    .line 2
    .line 3
    return-object v0
.end method

.method public B(Ljava/lang/String;)Lu7/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lu7/B<",
            "[",
            "Ljava/net/InetAddress;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/Y;

    .line 2
    .line 3
    invoke-direct {v0}, Lu7/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lr7/y;->k:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    new-instance v2, Lr7/y$f;

    .line 9
    .line 10
    invoke-direct {v2, p0, p1, v0}, Lr7/y$f;-><init>(Lr7/y;Ljava/lang/String;Lu7/Y;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public C(Ljava/lang/String;)Lu7/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lu7/B<",
            "Ljava/net/InetAddress;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lr7/y;->B(Ljava/lang/String;)Lu7/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lr7/u;

    .line 6
    .line 7
    invoke-direct {v0}, Lr7/u;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, v0}, Lu7/B;->G1(Lu7/a0;)Lu7/B;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final F(Lr7/b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/nio/channels/ClosedChannelException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lr7/b;->q()Lr7/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lr7/y;->a:Lr7/W;

    .line 6
    .line 7
    invoke-virtual {v1}, Lr7/W;->c()Ljava/nio/channels/Selector;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Lr7/H;->f(Ljava/nio/channels/Selector;)Ljava/nio/channels/SelectionKey;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Ljava/nio/channels/SelectionKey;->attach(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p0, v0}, Lr7/b;->O(Lr7/y;Ljava/nio/channels/SelectionKey;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public G()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/y;->f:Ljava/lang/Thread;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public H()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/y;->f:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public I()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/y;->a:Lr7/W;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public J()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lr7/y;->c:Z

    .line 4
    .line 5
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Lr7/y;->n0(Z)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw v0
.end method

.method public final synthetic K(Lr7/a;Ljava/nio/channels/DatagramChannel;Ljava/net/SocketAddress;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lr7/y;->F(Lr7/b;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2, p3}, Ljava/nio/channels/DatagramChannel;->connect(Ljava/net/SocketAddress;)Ljava/nio/channels/DatagramChannel;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    .line 6
    .line 7
    goto :goto_0

    .line 8
    :catch_0
    const/4 p1, 0x1

    .line 9
    new-array p1, p1, [Ljava/io/Closeable;

    .line 10
    .line 11
    const/4 p3, 0x0

    .line 12
    aput-object p2, p1, p3

    .line 13
    .line 14
    invoke-static {p1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method public final synthetic N(Ls7/i;IZLu7/Y;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, Ljava/nio/channels/DatagramChannel;->open()Ljava/nio/channels/DatagramChannel;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 5
    :try_start_1
    new-instance v1, Lr7/a;

    .line 6
    .line 7
    invoke-direct {v1}, Lr7/a;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lr7/b;->e(Ljava/nio/channels/DatagramChannel;)V

    .line 11
    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    new-instance p1, Ljava/net/InetSocketAddress;

    .line 16
    .line 17
    invoke-direct {p1, p2}, Ljava/net/InetSocketAddress;-><init>(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v2, Ljava/net/InetSocketAddress;

    .line 24
    .line 25
    invoke-interface {p1}, Ls7/i;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Ljava/net/InetAddress;

    .line 30
    .line 31
    invoke-direct {v2, p1, p2}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 32
    .line 33
    .line 34
    move-object p1, v2

    .line 35
    :goto_0
    if-eqz p3, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/nio/channels/DatagramChannel;->socket()Ljava/net/DatagramSocket;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p2, p3}, Ljava/net/DatagramSocket;->setReuseAddress(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {v0}, Ljava/nio/channels/DatagramChannel;->socket()Ljava/net/DatagramSocket;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2, p1}, Ljava/net/DatagramSocket;->bind(Ljava/net/SocketAddress;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v1}, Lr7/y;->F(Lr7/b;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p4, v1}, Lu7/Y;->R(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-nez p1, :cond_2

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :catch_1
    move-exception p1

    .line 65
    const/4 v0, 0x0

    .line 66
    :goto_1
    const/4 p2, 0x1

    .line 67
    new-array p2, p2, [Ljava/io/Closeable;

    .line 68
    .line 69
    const/4 p3, 0x0

    .line 70
    aput-object v0, p2, p3

    .line 71
    .line 72
    invoke-static {p2}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p4, p1}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    .line 76
    .line 77
    .line 78
    :cond_2
    :goto_2
    return-void
.end method

.method public final synthetic P(Lr7/a;Ljava/net/InetAddress;IZ)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Ljava/nio/channels/DatagramChannel;->open()Ljava/nio/channels/DatagramChannel;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 5
    :try_start_1
    invoke-virtual {p1, v0}, Lr7/b;->e(Ljava/nio/channels/DatagramChannel;)V

    .line 6
    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    new-instance p2, Ljava/net/InetSocketAddress;

    .line 11
    .line 12
    invoke-direct {p2, p3}, Ljava/net/InetSocketAddress;-><init>(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    new-instance v1, Ljava/net/InetSocketAddress;

    .line 19
    .line 20
    invoke-direct {v1, p2, p3}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 21
    .line 22
    .line 23
    move-object p2, v1

    .line 24
    :goto_0
    if-eqz p4, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/nio/channels/DatagramChannel;->socket()Ljava/net/DatagramSocket;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    invoke-virtual {p3, p4}, Ljava/net/DatagramSocket;->setReuseAddress(Z)V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {v0}, Ljava/nio/channels/DatagramChannel;->socket()Ljava/net/DatagramSocket;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-virtual {p3, p2}, Ljava/net/DatagramSocket;->bind(Ljava/net/SocketAddress;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lr7/y;->F(Lr7/b;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :goto_1
    const-string p2, "NIO"

    .line 45
    .line 46
    const-string p3, "Datagram error"

    .line 47
    .line 48
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x1

    .line 52
    new-array p1, p1, [Ljava/io/Closeable;

    .line 53
    .line 54
    const/4 p2, 0x0

    .line 55
    aput-object v0, p1, p2

    .line 56
    .line 57
    invoke-static {p1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 58
    .line 59
    .line 60
    :catch_1
    :goto_2
    return-void
.end method

.method public U(Ljava/net/InetAddress;ILs7/e;)Lr7/z;
    .locals 8

    .line 1
    new-instance v6, Lr7/y$m;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v6, v0}, Lr7/y$m;-><init>(Lr7/y$a;)V

    .line 5
    .line 6
    .line 7
    new-instance v7, Lr7/y$b;

    .line 8
    .line 9
    move-object v0, v7

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    move v3, p2

    .line 13
    move-object v4, p3

    .line 14
    move-object v5, v6

    .line 15
    invoke-direct/range {v0 .. v5}, Lr7/y$b;-><init>(Lr7/y;Ljava/net/InetAddress;ILs7/e;Lr7/y$m;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v7}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, v6, Lr7/y$m;->a:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p1, Lr7/z;

    .line 24
    .line 25
    return-object p1
.end method

.method public X(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public Y(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public Z()Lr7/a;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1, v1}, Lr7/y;->a0(Ljava/net/InetAddress;IZ)Lr7/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public a0(Ljava/net/InetAddress;IZ)Lr7/a;
    .locals 8

    .line 1
    new-instance v6, Lr7/a;

    .line 2
    .line 3
    invoke-direct {v6}, Lr7/a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v7, Lr7/s;

    .line 7
    .line 8
    move-object v0, v7

    .line 9
    move-object v1, p0

    .line 10
    move-object v2, v6

    .line 11
    move-object v3, p1

    .line 12
    move v4, p2

    .line 13
    move v5, p3

    .line 14
    invoke-direct/range {v0 .. v5}, Lr7/s;-><init>(Lr7/y;Lr7/a;Ljava/net/InetAddress;IZ)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lr7/y;->A()Ljava/lang/Thread;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    if-eq p1, p2, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, v7}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    return-object v6

    .line 31
    :cond_0
    invoke-interface {v7}, Ljava/lang/Runnable;->run()V

    .line 32
    .line 33
    .line 34
    return-object v6
.end method

.method public b0(Ljava/lang/Runnable;)Lu7/a;
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lr7/y;->e0(Ljava/lang/Runnable;J)Lu7/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c0(Ls7/a;Ljava/lang/Exception;)Lu7/a;
    .locals 1

    .line 1
    new-instance v0, Lr7/t;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lr7/t;-><init>(Ls7/a;Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public e0(Ljava/lang/Runnable;J)Lu7/a;
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lr7/y;->c:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object p1, Lu7/M;->e:Lu7/a;

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-object p1

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    cmp-long v2, p2, v0

    .line 15
    .line 16
    if-lez v2, :cond_1

    .line 17
    .line 18
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    add-long/2addr v0, p2

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    if-nez v2, :cond_2

    .line 25
    .line 26
    iget p2, p0, Lr7/y;->d:I

    .line 27
    .line 28
    add-int/lit8 p3, p2, 0x1

    .line 29
    .line 30
    iput p3, p0, Lr7/y;->d:I

    .line 31
    .line 32
    int-to-long v0, p2

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    iget-object p2, p0, Lr7/y;->e:Ljava/util/PriorityQueue;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/util/PriorityQueue;->size()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-lez p2, :cond_3

    .line 41
    .line 42
    iget-object p2, p0, Lr7/y;->e:Ljava/util/PriorityQueue;

    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Lr7/y$o;

    .line 49
    .line 50
    iget-wide p2, p2, Lr7/y$o;->c:J

    .line 51
    .line 52
    const-wide/16 v2, 0x1

    .line 53
    .line 54
    sub-long/2addr p2, v2

    .line 55
    invoke-static {v0, v1, p2, p3}, Ljava/lang/Math;->min(JJ)J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    :cond_3
    :goto_0
    iget-object p2, p0, Lr7/y;->e:Ljava/util/PriorityQueue;

    .line 60
    .line 61
    new-instance p3, Lr7/y$o;

    .line 62
    .line 63
    invoke-direct {p3, p0, p1, v0, v1}, Lr7/y$o;-><init>(Lr7/y;Ljava/lang/Runnable;J)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2, p3}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lr7/y;->a:Lr7/W;

    .line 70
    .line 71
    if-nez p1, :cond_4

    .line 72
    .line 73
    invoke-virtual {p0}, Lr7/y;->g0()V

    .line 74
    .line 75
    .line 76
    :cond_4
    invoke-virtual {p0}, Lr7/y;->G()Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-nez p1, :cond_5

    .line 81
    .line 82
    iget-object p1, p0, Lr7/y;->a:Lr7/W;

    .line 83
    .line 84
    invoke-static {p1}, Lr7/y;->o0(Lr7/W;)V

    .line 85
    .line 86
    .line 87
    :cond_5
    monitor-exit p0

    .line 88
    return-object p3

    .line 89
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    throw p1
.end method

.method public f0(Ljava/lang/Runnable;)Lu7/a;
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lr7/y;->A()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return-object p1

    .line 16
    :cond_0
    const-wide/16 v0, -0x1

    .line 17
    .line 18
    invoke-virtual {p0, p1, v0, v1}, Lr7/y;->e0(Ljava/lang/Runnable;J)Lu7/a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final g0()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lr7/y;->a:Lr7/W;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    :try_start_1
    new-instance v0, Lr7/W;

    .line 7
    .line 8
    invoke-static {}, Ljava/nio/channels/spi/SelectorProvider;->provider()Ljava/nio/channels/spi/SelectorProvider;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/nio/channels/spi/SelectorProvider;->openSelector()Ljava/nio/channels/spi/AbstractSelector;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Lr7/W;-><init>(Ljava/nio/channels/Selector;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lr7/y;->a:Lr7/W;

    .line 20
    .line 21
    iget-object v1, p0, Lr7/y;->e:Ljava/util/PriorityQueue;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    :try_start_2
    new-instance v2, Lr7/y$h;

    .line 24
    .line 25
    iget-object v3, p0, Lr7/y;->b:Ljava/lang/String;

    .line 26
    .line 27
    invoke-direct {v2, p0, v3, v0, v1}, Lr7/y$h;-><init>(Lr7/y;Ljava/lang/String;Lr7/W;Ljava/util/PriorityQueue;)V

    .line 28
    .line 29
    .line 30
    iput-object v2, p0, Lr7/y;->f:Ljava/lang/Thread;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 33
    .line 34
    .line 35
    monitor-exit p0

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    goto :goto_1

    .line 39
    :catch_0
    move-exception v0

    .line 40
    new-instance v1, Ljava/lang/RuntimeException;

    .line 41
    .line 42
    const-string v2, "unable to create selector?"

    .line 43
    .line 44
    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    throw v1

    .line 48
    :cond_0
    iget-object v1, p0, Lr7/y;->e:Ljava/util/PriorityQueue;

    .line 49
    .line 50
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 51
    :try_start_3
    invoke-static {p0, v0, v1}, Lr7/y;->j0(Lr7/y;Lr7/W;Ljava/util/PriorityQueue;)V
    :try_end_3
    .catch Lr7/y$j; {:try_start_3 .. :try_end_3} :catch_1

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catch_1
    move-exception v1

    .line 56
    const-string v2, "NIO"

    .line 57
    .line 58
    const-string v3, "Selector closed"

    .line 59
    .line 60
    invoke-static {v2, v3, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 61
    .line 62
    .line 63
    :try_start_4
    invoke-virtual {v0}, Lr7/W;->c()Ljava/nio/channels/Selector;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 68
    .line 69
    .line 70
    :catch_2
    :goto_0
    return-void

    .line 71
    :goto_1
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 72
    throw v0
.end method

.method public h0(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lr7/y;->f:Ljava/lang/Thread;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lr7/y;->e:Ljava/util/PriorityQueue;

    .line 13
    .line 14
    invoke-static {p0, p1}, Lr7/y;->V(Lr7/y;Ljava/util/PriorityQueue;)J

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    monitor-enter p0

    .line 19
    :try_start_0
    iget-boolean v0, p0, Lr7/y;->c:Z

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    new-instance v0, Ljava/util/concurrent/Semaphore;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-direct {v0, v1}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Lr7/o;

    .line 34
    .line 35
    invoke-direct {v1, p1, v0}, Lr7/o;-><init>(Ljava/lang/Runnable;Ljava/util/concurrent/Semaphore;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v1}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 39
    .line 40
    .line 41
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    :try_start_1
    invoke-virtual {v0}, Ljava/util/concurrent/Semaphore;->acquire()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception p1

    .line 47
    const-string v0, "NIO"

    .line 48
    .line 49
    const-string v1, "run"

    .line 50
    .line 51
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void

    .line 55
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 56
    throw p1
.end method

.method public m0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lr7/y;->n0(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public n0(Z)V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lr7/y;->G()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Lr7/y;->a:Lr7/W;

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v2, Ljava/util/concurrent/Semaphore;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-direct {v2, v3}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iget-object v3, p0, Lr7/y;->e:Ljava/util/PriorityQueue;

    .line 21
    .line 22
    new-instance v4, Lr7/y$o;

    .line 23
    .line 24
    new-instance v5, Lr7/y$a;

    .line 25
    .line 26
    invoke-direct {v5, p0, v1, v2}, Lr7/y$a;-><init>(Lr7/y;Lr7/W;Ljava/util/concurrent/Semaphore;)V

    .line 27
    .line 28
    .line 29
    const-wide/16 v6, 0x0

    .line 30
    .line 31
    invoke-direct {v4, p0, v5, v6, v7}, Lr7/y$o;-><init>(Lr7/y;Ljava/lang/Runnable;J)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v4}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    sget-object v3, Lr7/y;->i:Ljava/util/concurrent/ExecutorService;

    .line 38
    .line 39
    new-instance v4, Lr7/q;

    .line 40
    .line 41
    invoke-direct {v4, v1}, Lr7/q;-><init>(Lr7/W;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v3, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v1}, Lr7/y;->l0(Lr7/W;)V

    .line 48
    .line 49
    .line 50
    new-instance v1, Ljava/util/PriorityQueue;

    .line 51
    .line 52
    sget-object v3, Lr7/y$p;->a:Lr7/y$p;

    .line 53
    .line 54
    const/4 v4, 0x1

    .line 55
    invoke-direct {v1, v4, v3}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    .line 56
    .line 57
    .line 58
    iput-object v1, p0, Lr7/y;->e:Ljava/util/PriorityQueue;

    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    iput-object v1, p0, Lr7/y;->a:Lr7/W;

    .line 62
    .line 63
    iput-object v1, p0, Lr7/y;->f:Ljava/lang/Thread;

    .line 64
    .line 65
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    if-nez v0, :cond_1

    .line 67
    .line 68
    if-eqz p1, :cond_1

    .line 69
    .line 70
    :try_start_1
    invoke-virtual {v2}, Ljava/util/concurrent/Semaphore;->acquire()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 71
    .line 72
    .line 73
    :catch_0
    :cond_1
    return-void

    .line 74
    :goto_0
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 75
    throw p1
.end method

.method public q(Ljava/lang/String;I)Lr7/a;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/nio/channels/DatagramChannel;->open()Ljava/nio/channels/DatagramChannel;

    .line 2
    .line 3
    .line 4
    move-result-object v5

    .line 5
    new-instance v6, Lr7/a;

    .line 6
    .line 7
    invoke-direct {v6}, Lr7/a;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v6, v5}, Lr7/b;->e(Ljava/nio/channels/DatagramChannel;)V

    .line 11
    .line 12
    .line 13
    new-instance v7, Lr7/y$g;

    .line 14
    .line 15
    move-object v0, v7

    .line 16
    move-object v1, p0

    .line 17
    move-object v2, p1

    .line 18
    move v3, p2

    .line 19
    move-object v4, v6

    .line 20
    invoke-direct/range {v0 .. v5}, Lr7/y$g;-><init>(Lr7/y;Ljava/lang/String;ILr7/a;Ljava/nio/channels/DatagramChannel;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v7}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    return-object v6
.end method

.method public r(Ljava/net/SocketAddress;)Lr7/a;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lr7/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lr7/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/nio/channels/DatagramChannel;->open()Ljava/nio/channels/DatagramChannel;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Lr7/b;->e(Ljava/nio/channels/DatagramChannel;)V

    .line 11
    .line 12
    .line 13
    new-instance v2, Lr7/p;

    .line 14
    .line 15
    invoke-direct {v2, p0, v0, v1, p1}, Lr7/p;-><init>(Lr7/y;Lr7/a;Ljava/nio/channels/DatagramChannel;Ljava/net/SocketAddress;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lr7/y;->A()Ljava/lang/Thread;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eq p1, v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, v2}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_0
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method public s(Ljava/net/InetSocketAddress;Ls7/b;Ls7/g;)Lr7/y$k;
    .locals 8

    .line 1
    new-instance v6, Lr7/y$k;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v6, p0, v0}, Lr7/y$k;-><init>(Lr7/y;Lr7/y$a;)V

    .line 5
    .line 6
    .line 7
    new-instance v7, Lr7/y$c;

    .line 8
    .line 9
    move-object v0, v7

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, v6

    .line 12
    move-object v3, p2

    .line 13
    move-object v4, p3

    .line 14
    move-object v5, p1

    .line 15
    invoke-direct/range {v0 .. v5}, Lr7/y$c;-><init>(Lr7/y;Lr7/y$k;Ls7/b;Ls7/g;Ljava/net/InetSocketAddress;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v7}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 19
    .line 20
    .line 21
    return-object v6
.end method

.method public t(Ljava/net/InetSocketAddress;Ls7/b;)Lu7/a;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lr7/y;->s(Ljava/net/InetSocketAddress;Ls7/b;Ls7/g;)Lr7/y$k;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public u(Ljava/lang/String;ILs7/b;)Lu7/a;
    .locals 0

    .line 1
    invoke-static {p1, p2}, Ljava/net/InetSocketAddress;->createUnresolved(Ljava/lang/String;I)Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p3}, Lr7/y;->v(Ljava/net/InetSocketAddress;Ls7/b;)Lu7/a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public v(Ljava/net/InetSocketAddress;Ls7/b;)Lu7/a;
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->isUnresolved()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lr7/y;->t(Ljava/net/InetSocketAddress;Ls7/b;)Lu7/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, Lu7/Y;

    .line 13
    .line 14
    invoke-direct {v0}, Lu7/Y;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getHostName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0, v1}, Lr7/y;->C(Ljava/lang/String;)Lu7/B;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Lu7/Y;->b(Lu7/a;)Z

    .line 26
    .line 27
    .line 28
    new-instance v2, Lr7/y$d;

    .line 29
    .line 30
    invoke-direct {v2, p0, p2, v0, p1}, Lr7/y$d;-><init>(Lr7/y;Ls7/b;Lu7/Y;Ljava/net/InetSocketAddress;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v1, v2}, Lu7/B;->N0(Lu7/C;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public w(Ljava/lang/String;IZLu7/C;)Lu7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "IZ",
            "Lu7/C<",
            "Lr7/a;",
            ">;)",
            "Lu7/a;"
        }
    .end annotation

    .line 1
    new-instance v0, Lr7/v;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lr7/v;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p2, p3, p4}, Lr7/y;->y(Ls7/i;IZLu7/C;)Lu7/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public x(Ljava/net/InetAddress;IZLu7/C;)Lu7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/InetAddress;",
            "IZ",
            "Lu7/C<",
            "Lr7/a;",
            ">;)",
            "Lu7/a;"
        }
    .end annotation

    .line 1
    new-instance v0, Lr7/r;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lr7/r;-><init>(Ljava/net/InetAddress;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p2, p3, p4}, Lr7/y;->y(Ls7/i;IZLu7/C;)Lu7/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final y(Ls7/i;IZLu7/C;)Lu7/a;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls7/i<",
            "Ljava/net/InetAddress;",
            ">;IZ",
            "Lu7/C<",
            "Lr7/a;",
            ">;)",
            "Lu7/a;"
        }
    .end annotation

    .line 1
    new-instance v6, Lu7/Y;

    .line 2
    .line 3
    invoke-direct {v6}, Lu7/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v6, p4}, Lu7/Y;->N0(Lu7/C;)V

    .line 7
    .line 8
    .line 9
    new-instance p4, Lr7/x;

    .line 10
    .line 11
    move-object v0, p4

    .line 12
    move-object v1, p0

    .line 13
    move-object v2, p1

    .line 14
    move v3, p2

    .line 15
    move v4, p3

    .line 16
    move-object v5, v6

    .line 17
    invoke-direct/range {v0 .. v5}, Lr7/x;-><init>(Lr7/y;Ls7/i;IZLu7/Y;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p4}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 21
    .line 22
    .line 23
    return-object v6
.end method

.method public z()V
    .locals 1

    .line 1
    new-instance v0, Lr7/y$i;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lr7/y$i;-><init>(Lr7/y;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 7
    .line 8
    .line 9
    return-void
.end method
