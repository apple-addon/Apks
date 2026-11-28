.class public abstract Lׅ/a12;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static A:Ljava/util/concurrent/LinkedBlockingQueue;

.field public static final B:Ljava/util/concurrent/ThreadPoolExecutor;

.field public static А:Ljava/util/concurrent/ThreadPoolExecutor;

.field public static final В:Lׅ/us;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v7, Lׅ/us;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-direct {v7, v0}, Lׅ/us;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v7, Lׅ/a12;->В:Lׅ/us;

    .line 8
    .line 9
    new-instance v8, Lׅ/z02;

    .line 10
    .line 11
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 15
    .line 16
    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 17
    .line 18
    new-instance v6, Ljava/util/concurrent/SynchronousQueue;

    .line 19
    .line 20
    invoke-direct {v6}, Ljava/util/concurrent/SynchronousQueue;-><init>()V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    const v2, 0x7fffffff

    .line 25
    .line 26
    .line 27
    const-wide/16 v3, 0x5

    .line 28
    .line 29
    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v8}, Ljava/util/concurrent/ThreadPoolExecutor;->setRejectedExecutionHandler(Ljava/util/concurrent/RejectedExecutionHandler;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 36
    .line 37
    return-void
.end method
