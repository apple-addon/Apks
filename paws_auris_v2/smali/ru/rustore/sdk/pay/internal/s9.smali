.class public final Lru/rustore/sdk/pay/internal/s9;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/v9;

.field public final synthetic b:Lru/rustore/sdk/pay/model/PurchaseId;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/v9;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/s9;->a:Lru/rustore/sdk/pay/internal/v9;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/s9;->b:Lru/rustore/sdk/pay/model/PurchaseId;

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
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 2
    .line 3
    check-cast p1, Lru/rustore/sdk/reactive/observable/ObservableEmitter;

    .line 4
    .line 5
    const-string v1, "emitter"

    .line 6
    .line 7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p1, Lru/rustore/sdk/reactive/observable/ObservableEmitter;->В:Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;

    .line 11
    .line 12
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/s9;->a:Lru/rustore/sdk/pay/internal/v9;

    .line 13
    .line 14
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/v9;->a:Lru/rustore/sdk/pay/internal/n5;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    const v4, 0xea60

    .line 24
    .line 25
    .line 26
    int-to-long v4, v4

    .line 27
    add-long/2addr v2, v4

    .line 28
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/s9;->a:Lru/rustore/sdk/pay/internal/v9;

    .line 29
    .line 30
    iget-object v5, p0, Lru/rustore/sdk/pay/internal/s9;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 31
    .line 32
    :try_start_0
    invoke-static {v4, p1, v5, v2, v3}, Lru/rustore/sdk/pay/internal/v9;->a(Lru/rustore/sdk/pay/internal/v9;Lru/rustore/sdk/reactive/observable/ObservableEmitter;Lru/rustore/sdk/pay/model/PurchaseId;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    move-object v2, v0

    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v2

    .line 38
    invoke-static {v2}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    :goto_0
    invoke-static {v2}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    if-eqz v2, :cond_0

    .line 47
    .line 48
    invoke-virtual {v1}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->isDisposed()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p1, v2}, Lru/rustore/sdk/reactive/observable/ObservableEmitter;->onError(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_0
    invoke-virtual {v1}, Lru/rustore/sdk/reactive/backpressure/processor/BufferEmitProcessor;->isDisposed()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-nez v1, :cond_1

    .line 63
    .line 64
    new-instance v1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;

    .line 65
    .line 66
    const-string v2, "Purchase status validation timeout"

    .line 67
    .line 68
    const/4 v3, 0x2

    .line 69
    const/4 v4, 0x0

    .line 70
    invoke-direct {v1, v2, v4, v3, v4}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentCommonException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v1}, Lru/rustore/sdk/reactive/observable/ObservableEmitter;->onError(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    :goto_1
    return-object v0
.end method
