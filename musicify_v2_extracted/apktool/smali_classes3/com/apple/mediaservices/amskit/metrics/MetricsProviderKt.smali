.class public final Lcom/apple/mediaservices/amskit/metrics/MetricsProviderKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "toCppVector",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/bindings/MetricsVector;",
        "",
        "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final synthetic access$toCppVector(Ljava/util/List;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProviderKt;->toCppVector(Ljava/util/List;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final toCppVector(Ljava/util/List;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/bindings/MetricsVector;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/MetricsVector;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/MetricsVector;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    int-to-long v1, v1

    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/MetricsVector;->reserve(J)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->takeValue$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    instance-of v2, v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 35
    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/EventUPtr;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/MetricsVector;->emplace_back(Lcom/apple/mediaservices/amskit/bindings/EventUPtr;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    instance-of p0, v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 51
    .line 52
    if-eqz p0, :cond_1

    .line 53
    .line 54
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 55
    .line 56
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 61
    .line 62
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :cond_1
    new-instance p0, Lai/n;

    .line 68
    .line 69
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 70
    .line 71
    .line 72
    throw p0

    .line 73
    :cond_2
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 74
    .line 75
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0
.end method
