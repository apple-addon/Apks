.class final Lru/rustore/sdk/core/tasks/Task$setTaskResult$2$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic B:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/core/tasks/Task;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lru/rustore/sdk/core/tasks/Task$setTaskResult$2$1;->B:Ljava/lang/Throwable;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lru/rustore/sdk/core/tasks/ListenerHandler;

    invoke-virtual {p0, p1}, Lru/rustore/sdk/core/tasks/Task$setTaskResult$2$1;->invoke(Lru/rustore/sdk/core/tasks/ListenerHandler;)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public final invoke(Lru/rustore/sdk/core/tasks/ListenerHandler;)V
    .locals 3

    const-string v0, "listener"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p1, Lru/rustore/sdk/core/tasks/ListenerHandler;->B:Lru/rustore/sdk/core/tasks/OnFailureListener;

    if-eqz v0, :cond_0

    .line 3
    iget-object p1, p1, Lru/rustore/sdk/core/tasks/ListenerHandler;->А:Ljava/util/concurrent/Executor;

    .line 4
    new-instance v1, Lru/rustore/sdk/core/tasks/Task$setTaskResult$2$1$1;

    iget-object v2, p0, Lru/rustore/sdk/core/tasks/Task$setTaskResult$2$1;->B:Ljava/lang/Throwable;

    invoke-direct {v1, v0, v2}, Lru/rustore/sdk/core/tasks/Task$setTaskResult$2$1$1;-><init>(Lru/rustore/sdk/core/tasks/OnFailureListener;Ljava/lang/Throwable;)V

    .line 5
    invoke-static {p1, v1}, Lru/rustore/sdk/core/tasks/Task;->А(Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)V

    :cond_0
    return-void
.end method
