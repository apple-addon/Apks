.class public final Lru/rustore/sdk/core/tasks/Task;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/core/tasks/Task$Companion;,
        Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;
    }
.end annotation


# static fields
.field public static final Companion:Lru/rustore/sdk/core/tasks/Task$Companion;


# instance fields
.field public final B:Ljava/util/ArrayList;

.field public volatile А:Lkotlin/Result;

.field public final В:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/core/tasks/Task$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/core/tasks/Task;->Companion:Lru/rustore/sdk/core/tasks/Task$Companion;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/core/tasks/Task;->В:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance p1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lru/rustore/sdk/core/tasks/Task;->B:Ljava/util/ArrayList;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic access$runWithFallbackToMain(Lru/rustore/sdk/core/tasks/Task;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2}, Lru/rustore/sdk/core/tasks/Task;->А(Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static final access$setTaskResult(Lru/rustore/sdk/core/tasks/Task;Ljava/lang/Object;)V
    .locals 2

    .line 2
    monitor-enter p0

    .line 3
    :try_start_0
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/Task;->А:Lkotlin/Result;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    .line 4
    :cond_0
    :try_start_1
    invoke-static {p1}, Lkotlin/Result;->box-impl(Ljava/lang/Object;)Lkotlin/Result;

    move-result-object v0

    iput-object v0, p0, Lru/rustore/sdk/core/tasks/Task;->А:Lkotlin/Result;

    .line 5
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/Task;->В:Ljava/util/ArrayList;

    new-instance v1, Lru/rustore/sdk/core/tasks/Task$setTaskResult$1$1;

    invoke-direct {v1, p0, p1}, Lru/rustore/sdk/core/tasks/Task$setTaskResult$1$1;-><init>(Lru/rustore/sdk/core/tasks/Task;Ljava/lang/Object;)V

    invoke-static {v0, v1}, Lru/rustore/sdk/core/tasks/TaskKt;->access$forEachWithDeletion(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    .line 6
    iget-object p1, p0, Lru/rustore/sdk/core/tasks/Task;->B:Ljava/util/ArrayList;

    new-instance v0, Lru/rustore/sdk/core/tasks/Task$notifyCompletionListeners$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lru/rustore/sdk/core/tasks/Task$notifyCompletionListeners$1;-><init>(Lru/rustore/sdk/core/tasks/Task;Ljava/lang/Throwable;)V

    invoke-static {p1, v0}, Lru/rustore/sdk/core/tasks/TaskKt;->access$forEachWithDeletion(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public static final synthetic access$setTaskResult(Lru/rustore/sdk/core/tasks/Task;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lru/rustore/sdk/core/tasks/Task;->A(Ljava/lang/Throwable;)V

    return-void
.end method

.method public static А(Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    new-instance v0, Lׅ/yu;

    .line 4
    .line 5
    const/4 v1, 0x7

    .line 6
    invoke-direct {v0, p1, v1}, Lׅ/yu;-><init>(Lkotlin/jvm/functions/Function0;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p0, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-object p0, Lru/rustore/sdk/core/tasks/TaskThreadHelper;->INSTANCE:Lru/rustore/sdk/core/tasks/TaskThreadHelper;

    .line 14
    .line 15
    invoke-virtual {p0}, Lru/rustore/sdk/core/tasks/TaskThreadHelper;->getMainHandler()Landroid/os/Handler;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    new-instance v0, Lׅ/yu;

    .line 20
    .line 21
    const/16 v1, 0x8

    .line 22
    .line 23
    invoke-direct {v0, p1, v1}, Lׅ/yu;-><init>(Lkotlin/jvm/functions/Function0;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/Task;->А:Lkotlin/Result;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lkotlin/Result;->box-impl(Ljava/lang/Object;)Lkotlin/Result;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lru/rustore/sdk/core/tasks/Task;->А:Lkotlin/Result;

    .line 17
    .line 18
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/Task;->В:Ljava/util/ArrayList;

    .line 19
    .line 20
    new-instance v1, Lru/rustore/sdk/core/tasks/Task$setTaskResult$2$1;

    .line 21
    .line 22
    invoke-direct {v1, p0, p1}, Lru/rustore/sdk/core/tasks/Task$setTaskResult$2$1;-><init>(Lru/rustore/sdk/core/tasks/Task;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v1}, Lru/rustore/sdk/core/tasks/TaskKt;->access$forEachWithDeletion(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/Task;->B:Ljava/util/ArrayList;

    .line 29
    .line 30
    new-instance v1, Lru/rustore/sdk/core/tasks/Task$notifyCompletionListeners$1;

    .line 31
    .line 32
    invoke-direct {v1, p0, p1}, Lru/rustore/sdk/core/tasks/Task$notifyCompletionListeners$1;-><init>(Lru/rustore/sdk/core/tasks/Task;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v0, v1}, Lru/rustore/sdk/core/tasks/TaskKt;->access$forEachWithDeletion(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    .line 37
    .line 38
    monitor-exit p0

    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    monitor-exit p0

    .line 42
    throw p1
.end method

.method public final B(Lru/rustore/sdk/core/tasks/OnSuccessListener;Lru/rustore/sdk/core/tasks/OnFailureListener;Ljava/util/concurrent/Executor;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/Task;->А:Lkotlin/Result;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/Task;->В:Ljava/util/ArrayList;

    .line 7
    .line 8
    new-instance v1, Lru/rustore/sdk/core/tasks/ListenerHandler;

    .line 9
    .line 10
    invoke-direct {v1, p1, p2, p3}, Lru/rustore/sdk/core/tasks/ListenerHandler;-><init>(Lru/rustore/sdk/core/tasks/OnSuccessListener;Lru/rustore/sdk/core/tasks/OnFailureListener;Ljava/util/concurrent/Executor;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-virtual {v0}, Lkotlin/Result;->unbox-impl()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    instance-of v2, v1, Lkotlin/Result$Failure;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    :cond_1
    invoke-virtual {v0}, Lkotlin/Result;->unbox-impl()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    new-instance v2, Lru/rustore/sdk/core/tasks/Task$addListener$1$1;

    .line 41
    .line 42
    invoke-direct {v2, p1, v1}, Lru/rustore/sdk/core/tasks/Task$addListener$1$1;-><init>(Lru/rustore/sdk/core/tasks/OnSuccessListener;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p3, v2}, Lru/rustore/sdk/core/tasks/Task;->А(Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    if-eqz v0, :cond_3

    .line 49
    .line 50
    if-eqz p2, :cond_3

    .line 51
    .line 52
    new-instance p1, Lru/rustore/sdk/core/tasks/Task$addListener$1$2;

    .line 53
    .line 54
    invoke-direct {p1, p2, v0}, Lru/rustore/sdk/core/tasks/Task$addListener$1$2;-><init>(Lru/rustore/sdk/core/tasks/OnFailureListener;Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p3, p1}, Lru/rustore/sdk/core/tasks/Task;->А(Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    :cond_3
    :goto_0
    monitor-exit p0

    .line 61
    return-void

    .line 62
    :goto_1
    monitor-exit p0

    .line 63
    throw p1
.end method

.method public final addOnCompletionListener(Ljava/util/concurrent/Executor;Lru/rustore/sdk/core/tasks/OnCompletionListener;)Lru/rustore/sdk/core/tasks/Task;
    .locals 1

    const-string v0, "executor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onCompletionListener"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0, p2, p1}, Lru/rustore/sdk/core/tasks/Task;->В(Lru/rustore/sdk/core/tasks/OnCompletionListener;Ljava/util/concurrent/Executor;)V

    return-object p0
.end method

.method public final addOnCompletionListener(Lru/rustore/sdk/core/tasks/OnCompletionListener;)Lru/rustore/sdk/core/tasks/Task;
    .locals 1

    const-string v0, "onCompletionListener"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lru/rustore/sdk/core/tasks/Task;->В(Lru/rustore/sdk/core/tasks/OnCompletionListener;Ljava/util/concurrent/Executor;)V

    return-object p0
.end method

.method public final addOnFailureListener(Ljava/util/concurrent/Executor;Lru/rustore/sdk/core/tasks/OnFailureListener;)Lru/rustore/sdk/core/tasks/Task;
    .locals 1

    const-string v0, "executor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p2, p1}, Lru/rustore/sdk/core/tasks/Task;->B(Lru/rustore/sdk/core/tasks/OnSuccessListener;Lru/rustore/sdk/core/tasks/OnFailureListener;Ljava/util/concurrent/Executor;)V

    return-object p0
.end method

.method public final addOnFailureListener(Lru/rustore/sdk/core/tasks/OnFailureListener;)Lru/rustore/sdk/core/tasks/Task;
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0, p1, v0}, Lru/rustore/sdk/core/tasks/Task;->B(Lru/rustore/sdk/core/tasks/OnSuccessListener;Lru/rustore/sdk/core/tasks/OnFailureListener;Ljava/util/concurrent/Executor;)V

    return-object p0
.end method

.method public final addOnSuccessListener(Ljava/util/concurrent/Executor;Lru/rustore/sdk/core/tasks/OnSuccessListener;)Lru/rustore/sdk/core/tasks/Task;
    .locals 1

    const-string v0, "executor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p2, v0, p1}, Lru/rustore/sdk/core/tasks/Task;->B(Lru/rustore/sdk/core/tasks/OnSuccessListener;Lru/rustore/sdk/core/tasks/OnFailureListener;Ljava/util/concurrent/Executor;)V

    return-object p0
.end method

.method public final addOnSuccessListener(Lru/rustore/sdk/core/tasks/OnSuccessListener;)Lru/rustore/sdk/core/tasks/Task;
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0, v0}, Lru/rustore/sdk/core/tasks/Task;->B(Lru/rustore/sdk/core/tasks/OnSuccessListener;Lru/rustore/sdk/core/tasks/OnFailureListener;Ljava/util/concurrent/Executor;)V

    return-object p0
.end method

.method public final await()Ljava/lang/Object;
    .locals 3

    const-wide/high16 v0, -0x8000000000000000L

    .line 1
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p0, v0, v1, v2}, Lru/rustore/sdk/core/tasks/Task;->await(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final await(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 4

    const-string v0, "unit"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 3
    iget-object v1, p0, Lru/rustore/sdk/core/tasks/Task;->А:Lkotlin/Result;

    if-eqz v1, :cond_0

    .line 4
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    goto :goto_0

    .line 5
    :cond_0
    new-instance v1, Lׅ/X;

    const/16 v2, 0xd

    invoke-direct {v1, v2, v0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 6
    sget-object v2, Lru/rustore/sdk/core/tasks/TaskThreadHelper;->INSTANCE:Lru/rustore/sdk/core/tasks/TaskThreadHelper;

    invoke-virtual {v2}, Lru/rustore/sdk/core/tasks/TaskThreadHelper;->getExecutorService()Ljava/util/concurrent/ExecutorService;

    move-result-object v2

    .line 7
    invoke-virtual {p0, v1, v2}, Lru/rustore/sdk/core/tasks/Task;->В(Lru/rustore/sdk/core/tasks/OnCompletionListener;Ljava/util/concurrent/Executor;)V

    :goto_0
    const-wide/high16 v1, -0x8000000000000000L

    cmp-long v3, p1, v1

    if-nez v3, :cond_1

    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V

    goto :goto_1

    .line 9
    :cond_1
    invoke-virtual {v0, p1, p2, p3}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 10
    :goto_1
    iget-object p1, p0, Lru/rustore/sdk/core/tasks/Task;->А:Lkotlin/Result;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lkotlin/Result;->unbox-impl()Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lkotlin/LazyKt;->throwOnFailure(Ljava/lang/Object;)V

    return-object p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Required value was null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final cancel()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/core/tasks/TaskCancellationException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lru/rustore/sdk/core/tasks/Task;->A(Ljava/lang/Throwable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final В(Lru/rustore/sdk/core/tasks/OnCompletionListener;Ljava/util/concurrent/Executor;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/Task;->А:Lkotlin/Result;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/core/tasks/Task;->B:Ljava/util/ArrayList;

    .line 7
    .line 8
    new-instance v1, Lru/rustore/sdk/core/tasks/CompletionHandler;

    .line 9
    .line 10
    invoke-direct {v1, p1, p2}, Lru/rustore/sdk/core/tasks/CompletionHandler;-><init>(Lru/rustore/sdk/core/tasks/OnCompletionListener;Ljava/util/concurrent/Executor;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-virtual {v0}, Lkotlin/Result;->unbox-impl()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lru/rustore/sdk/core/tasks/Task$addCompletionListener$1$1;

    .line 28
    .line 29
    invoke-direct {v1, p1, v0}, Lru/rustore/sdk/core/tasks/Task$addCompletionListener$1$1;-><init>(Lru/rustore/sdk/core/tasks/OnCompletionListener;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p2, v1}, Lru/rustore/sdk/core/tasks/Task;->А(Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    :goto_0
    monitor-exit p0

    .line 36
    return-void

    .line 37
    :goto_1
    monitor-exit p0

    .line 38
    throw p1
.end method
