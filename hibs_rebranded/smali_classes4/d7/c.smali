.class public Ld7/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld7/d;


# instance fields
.field public a:Ld7/a;

.field public b:Ljava/util/concurrent/Executor;

.field public c:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ld7/a;

    .line 5
    .line 6
    new-instance v1, Ld7/c$a;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Ld7/c$a;-><init>(Ld7/c;)V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-direct {v0, v2, v1}, Ld7/a;-><init>(ILjava/util/concurrent/ThreadFactory;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Ld7/c;->a:Ld7/a;

    .line 16
    .line 17
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Ld7/c;->b:Ljava/util/concurrent/Executor;

    .line 22
    .line 23
    new-instance v0, Ld7/e;

    .line 24
    .line 25
    invoke-direct {v0}, Ld7/e;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Ld7/c;->c:Ljava/util/concurrent/Executor;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public a()Ld7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Ld7/c;->a:Ld7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public forBackgroundTasks()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    iget-object v0, p0, Ld7/c;->b:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method

.method public forMainThreadTasks()Ljava/util/concurrent/Executor;
    .locals 1

    .line 1
    iget-object v0, p0, Ld7/c;->c:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object v0
.end method

.method public shutdown()V
    .locals 1

    .line 1
    iget-object v0, p0, Ld7/c;->a:Ld7/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
