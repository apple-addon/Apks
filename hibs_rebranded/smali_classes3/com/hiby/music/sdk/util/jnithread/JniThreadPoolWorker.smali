.class public Lcom/hiby/music/sdk/util/jnithread/JniThreadPoolWorker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field func:I

.field parent:Ljava/util/concurrent/ThreadPoolExecutor;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/ThreadPoolExecutor;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lcom/hiby/music/sdk/util/jnithread/JniThreadPoolWorker;->func:I

    .line 5
    .line 6
    iput-object p1, p0, Lcom/hiby/music/sdk/util/jnithread/JniThreadPoolWorker;->parent:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public native native_run(Ljava/util/concurrent/ThreadPoolExecutor;I)V
.end method

.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/util/jnithread/JniThreadPoolWorker;->parent:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lcom/hiby/music/sdk/util/jnithread/JniThreadPoolWorker;->func:I

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/hiby/music/sdk/util/jnithread/JniThreadPoolWorker;->native_run(Ljava/util/concurrent/ThreadPoolExecutor;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
