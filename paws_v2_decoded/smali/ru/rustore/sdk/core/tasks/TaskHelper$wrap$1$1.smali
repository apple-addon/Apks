.class final Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1;->invoke(Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "ru.rustore.sdk.core.tasks.TaskHelper$wrap$1$1"
    f = "TaskHelper.kt"
    l = {
        0x14
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic A:Ljava/lang/Object;

.field public B:I

.field public final synthetic X:Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;

.field public final synthetic x:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->X:Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->x:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    invoke-direct {p0, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3

    .line 1
    new-instance v0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->X:Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;

    .line 4
    .line 5
    iget-object v2, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->x:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;-><init>(Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->A:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lׅ/hp;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->invoke(Lׅ/hp;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Lׅ/hp;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p1

    check-cast p1, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;

    sget-object p2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    invoke-virtual {p1, p2}, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->B:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-static {p1}, Lkotlin/LazyKt;->throwOnFailure(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    goto :goto_1

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-static {p1}, Lkotlin/LazyKt;->throwOnFailure(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->A:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Lׅ/hp;

    .line 28
    .line 29
    iget-object p1, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->x:Lkotlin/jvm/functions/Function1;

    .line 30
    .line 31
    :try_start_1
    iput v1, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->B:I

    .line 32
    .line 33
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 38
    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    return-object v0

    .line 42
    :goto_0
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :cond_2
    :goto_1
    instance-of v0, p1, Lkotlin/Result$Failure;

    .line 47
    .line 48
    iget-object v1, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;->X:Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;

    .line 49
    .line 50
    if-nez v0, :cond_3

    .line 51
    .line 52
    invoke-virtual {v1, p1}, Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;->setTaskSuccessResult(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    invoke-static {p1}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    invoke-virtual {v1, p1}, Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;->setTaskErrorResult(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :cond_4
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p1
.end method
