.class public final Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0087@\u00a2\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u0012H\u0087@\u00a2\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0087@\u00a2\u0006\u0002\u0010\u000fJ\"\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u0012H\u0087@\u00a2\u0006\u0002\u0010\u0013J \u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0087@\u00a2\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0087@\u00a2\u0006\u0002\u0010\u0019J\u0006\u0010\u001b\u001a\u00020\u000cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;",
        "",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;)V",
        "nativeMetricsProvider",
        "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;",
        "getNativeMetricsProvider",
        "()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;",
        "postEvent",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "event",
        "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;",
        "(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "postEvents",
        "events",
        "",
        "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "enqueueEvent",
        "enqueueEvents",
        "flushQueuedEvents",
        "topic",
        "",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "dropQueuedEvents",
        "cancel",
        "Event",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;)V
    .locals 1

    .line 1
    const-string v0, "amsKit"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic dropQueuedEvents$default(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;Ljava/lang/String;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->dropQueuedEvents(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic flushQueuedEvents$default(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;Ljava/lang/String;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->flushQueuedEvents(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/AMSKit;->getNativeMetricsProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "<get-nativeMetricsProvider>(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method


# virtual methods
.method public final cancel()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;->cancel()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final dropQueuedEvents(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;->dropQueuedEvents()Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 20
    .line 21
    if-ne p0, p1, :cond_0

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;->dropQueuedEvents(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 44
    .line 45
    if-ne p0, p1, :cond_2

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_2
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 49
    .line 50
    return-object p0
.end method

.method public final enqueueEvent(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->takeValue$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/EventUPtr;

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;->enqueueEvent(Lcom/apple/mediaservices/amskit/bindings/EventUPtr;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_0
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 35
    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 45
    .line 46
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_1
    new-instance p0, Lai/n;

    .line 52
    .line 53
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 54
    .line 55
    .line 56
    throw p0
.end method

.method public final enqueueEvents(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsProviderKt;->access$toCppVector(Ljava/util/List;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/MetricsVector;

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;->enqueueEvents(Lcom/apple/mediaservices/amskit/bindings/MetricsVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_0
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 35
    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 45
    .line 46
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_1
    new-instance p0, Lai/n;

    .line 52
    .line 53
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 54
    .line 55
    .line 56
    throw p0
.end method

.method public final flushQueuedEvents(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;->flushQueuedEvents()Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 20
    .line 21
    if-ne p0, p1, :cond_0

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;->flushQueuedEvents(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 44
    .line 45
    if-ne p0, p1, :cond_2

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_2
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 49
    .line 50
    return-object p0
.end method

.method public final postEvent(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->takeValue$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/EventUPtr;

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;->postEvent(Lcom/apple/mediaservices/amskit/bindings/EventUPtr;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    if-ne p0, p1, :cond_0

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_0
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_1
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 38
    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 48
    .line 49
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_2
    new-instance p0, Lai/n;

    .line 55
    .line 56
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 57
    .line 58
    .line 59
    throw p0
.end method

.method public final postEvents(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsProviderKt;->access$toCppVector(Ljava/util/List;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/MetricsVector;

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;->postEvents(Lcom/apple/mediaservices/amskit/bindings/MetricsVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->getNativeMetricsProvider()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_0
    instance-of p0, p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 35
    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 45
    .line 46
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_1
    new-instance p0, Lai/n;

    .line 52
    .line 53
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 54
    .line 55
    .line 56
    throw p0
.end method
