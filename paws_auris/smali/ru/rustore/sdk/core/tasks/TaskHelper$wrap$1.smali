.class final Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/core/tasks/TaskHelper;->wrap(Lׅ/jq;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/core/tasks/Task;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Lkotlin/jvm/functions/Function1;

.field public final synthetic B:Lׅ/vp;


# direct methods
.method public constructor <init>(Lׅ/vp;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1;->B:Lׅ/vp;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1;->A:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;

    invoke-virtual {p0, p1}, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1;->invoke(Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public final invoke(Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;)V
    .locals 6

    const-string v0, "$this$create"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;

    iget-object v1, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1;->A:Lkotlin/jvm/functions/Function1;

    const/4 v2, 0x0

    invoke-direct {v0, p1, v1, v2}, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1$1;-><init>(Lru/rustore/sdk/core/tasks/Task$TaskResultProvider;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 3
    iget-object p1, p0, Lru/rustore/sdk/core/tasks/TaskHelper$wrap$1;->B:Lׅ/vp;

    iget-object p1, p1, Lׅ/vp;->B:Lkotlin/coroutines/CoroutineContext;

    .line 4
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v2, Lׅ/gq;->X:Lׅ/gq;

    invoke-interface {p1, v1, v2}, Lkotlin/coroutines/CoroutineContext;->fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    .line 5
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    .line 6
    sget-object v3, Lkotlin/coroutines/EmptyCoroutineContext;->INSTANCE:Lkotlin/coroutines/EmptyCoroutineContext;

    if-nez v2, :cond_0

    if-nez v1, :cond_0

    .line 7
    invoke-interface {p1, v3}, Lkotlin/coroutines/CoroutineContext;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    move-result-object p1

    goto :goto_0

    .line 8
    :cond_0
    new-instance v2, Lׅ/gq;

    const/4 v4, 0x2

    const/4 v5, 0x5

    .line 9
    invoke-direct {v2, v4, v5}, Lׅ/gq;-><init>(II)V

    .line 10
    invoke-interface {p1, v3, v2}, Lkotlin/coroutines/CoroutineContext;->fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/coroutines/CoroutineContext;

    if-eqz v1, :cond_1

    .line 11
    move-object v1, v3

    check-cast v1, Lkotlin/coroutines/CoroutineContext;

    sget-object v2, Lׅ/gq;->A:Lׅ/gq;

    invoke-interface {v1, v3, v2}, Lkotlin/coroutines/CoroutineContext;->fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v3

    .line 12
    :cond_1
    check-cast v3, Lkotlin/coroutines/CoroutineContext;

    invoke-interface {p1, v3}, Lkotlin/coroutines/CoroutineContext;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    move-result-object p1

    .line 13
    :goto_0
    sget-object v1, Lׅ/mw;->В:Lׅ/nt;

    if-eq p1, v1, :cond_2

    .line 14
    sget-object v2, Lkotlin/coroutines/ContinuationInterceptor;->Key:Lkotlin/coroutines/ContinuationInterceptor$Key;

    invoke-interface {p1, v2}, Lkotlin/coroutines/CoroutineContext;->get(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    move-result-object v2

    if-nez v2, :cond_2

    .line 15
    invoke-interface {p1, v1}, Lkotlin/coroutines/CoroutineContext;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    move-result-object p1

    .line 16
    :cond_2
    new-instance v1, Lׅ/uw1;

    const/4 v2, 0x1

    .line 17
    invoke-direct {v1, p1, v2}, Lׅ/v0;-><init>(Lkotlin/coroutines/CoroutineContext;Z)V

    .line 18
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 19
    :try_start_0
    invoke-static {v1, v1, v0}, Lkotlin/text/CharsKt;->A(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/Continuation;Lkotlin/jvm/functions/Function2;)Lkotlin/coroutines/Continuation;

    move-result-object v0

    invoke-static {v0}, Lkotlin/text/CharsKt;->х(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object v0

    invoke-static {p1, v0}, Lׅ/cy0;->w(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 20
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    invoke-virtual {v1, v0}, Lׅ/v0;->resumeWith(Ljava/lang/Object;)V

    .line 21
    throw p1
.end method
