.class public final Lru/rustore/sdk/reactive/single/SingleBlockingGetKt;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final blockingGet(Lru/rustore/sdk/reactive/single/Single;)Ljava/lang/Object;
    .locals 4

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/util/concurrent/CountDownLatch;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-direct {v1, v2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lru/rustore/sdk/reactive/single/SingleBlockingGetKt$blockingGet$disposable$1;

    .line 18
    .line 19
    invoke-direct {v2, v0, v1}, Lru/rustore/sdk/reactive/single/SingleBlockingGetKt$blockingGet$disposable$1;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/util/concurrent/CountDownLatch;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lru/rustore/sdk/reactive/single/SingleBlockingGetKt$blockingGet$disposable$2;

    .line 23
    .line 24
    invoke-direct {v3, v0, v1}, Lru/rustore/sdk/reactive/single/SingleBlockingGetKt$blockingGet$disposable$2;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/util/concurrent/CountDownLatch;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v2, v3}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    :try_start_0
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    check-cast p0, Lru/rustore/sdk/reactive/single/SingleSubscribeObserver;

    .line 35
    .line 36
    invoke-virtual {p0}, Lru/rustore/sdk/reactive/single/SingleSubscribeObserver;->dispose()V

    .line 37
    .line 38
    .line 39
    iget-object p0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 40
    .line 41
    if-eqz p0, :cond_0

    .line 42
    .line 43
    check-cast p0, Lkotlin/Result;

    .line 44
    .line 45
    invoke-virtual {p0}, Lkotlin/Result;->unbox-impl()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    const-string v0, "Required value was null."

    .line 53
    .line 54
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    check-cast p0, Lru/rustore/sdk/reactive/single/SingleSubscribeObserver;

    .line 60
    .line 61
    invoke-virtual {p0}, Lru/rustore/sdk/reactive/single/SingleSubscribeObserver;->dispose()V

    .line 62
    .line 63
    .line 64
    throw v0
.end method
