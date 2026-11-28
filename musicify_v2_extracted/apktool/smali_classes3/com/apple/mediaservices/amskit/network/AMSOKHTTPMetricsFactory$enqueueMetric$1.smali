.class final Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->enqueueMetric(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;)LNj/r0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$enqueueMetric$1"
    f = "AMSOKHTTPMetricsFactory.kt"
    l = {
        0x4e,
        0x6c
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $listener:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;",
            "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->$listener:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->invokeSuspend$lambda$5(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lcom/apple/mediaservices/amskit/bag/Bag;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->invokeSuspend$lambda$0(Lcom/apple/mediaservices/amskit/bag/Bag;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$0(Lcom/apple/mediaservices/amskit/bag/Bag;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;->Companion:Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig$Companion;->fromBag(Lcom/apple/mediaservices/amskit/bag/Bag;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final invokeSuspend$lambda$5(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;)Lkotlin/Unit;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->getRequestURL()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setRequestURL(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->getStatusCode()Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setStatusCode(Ljava/lang/Long;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->getRequestMethod()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->withRequestMethod(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->getHeaders()Ljk/t;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->AppleTimingApp()Lorg/bytedeco/javacpp/BytePointer;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const-string v2, "getString(...)"

    .line 37
    .line 38
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setAppleTimingApp(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->ClientCorrelationKey()Lorg/bytedeco/javacpp/BytePointer;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setCorrelationKey(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->XAppleApplicationSite()Lorg/bytedeco/javacpp/BytePointer;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setDataCenterEnvironment(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->XCache()Lorg/bytedeco/javacpp/BytePointer;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setEdgeNodeCacheStatus(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->WT()Lorg/bytedeco/javacpp/BytePointer;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setWtResponseHeader(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->XXDC()Lorg/bytedeco/javacpp/BytePointer;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v1}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setXxdcResponseHeader(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->HeaderDate()Lorg/bytedeco/javacpp/BytePointer;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    if-eqz v0, :cond_0

    .line 154
    .line 155
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->withResponseTimePoint(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    :cond_0
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;->getError()Ljava/io/IOException;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    if-eqz p0, :cond_1

    .line 163
    .line 164
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->withError(Ljava/lang/Throwable;)V

    .line 165
    .line 166
    .line 167
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 168
    .line 169
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->$listener:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;-><init>(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 15

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    move-object/from16 p0, p1

    .line 17
    .line 18
    goto/16 :goto_2

    .line 19
    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    move-object/from16 v1, p1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;

    .line 38
    .line 39
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->access$getBagService$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;)Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    iput v3, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->label:I

    .line 44
    .line 45
    const/4 v6, 0x0

    .line 46
    const/4 v7, 0x0

    .line 47
    const/4 v5, 0x0

    .line 48
    const/4 v9, 0x7

    .line 49
    const/4 v10, 0x0

    .line 50
    move-object v8, p0

    .line 51
    invoke-static/range {v4 .. v10}, Lcom/apple/mediaservices/amskit/bag/BagService;->createBag$default(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-ne v1, v0, :cond_3

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    :goto_0
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 59
    .line 60
    new-instance v3, Lcom/apple/mediaservices/amskit/network/a;

    .line 61
    .line 62
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-static {v1, v3}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->flatMap(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    instance-of v3, v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 70
    .line 71
    if-eqz v3, :cond_6

    .line 72
    .line 73
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 74
    .line 75
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    move-object v12, v1

    .line 80
    check-cast v12, Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;

    .line 81
    .line 82
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;

    .line 83
    .line 84
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->access$getMetricsSamplingProvider$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;)Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v1, v12}, Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;->shouldSendMetrics(Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_4

    .line 93
    .line 94
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 95
    .line 96
    return-object p0

    .line 97
    :cond_4
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->$listener:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;

    .line 98
    .line 99
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;

    .line 100
    .line 101
    invoke-static {v3}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->access$getContext$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;)Landroid/content/Context;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-virtual {v1, v3}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;->getMetrics(Landroid/content/Context;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 106
    .line 107
    .line 108
    move-result-object v13

    .line 109
    new-instance v9, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;

    .line 110
    .line 111
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;

    .line 112
    .line 113
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->access$getAmsKit$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;)Lcom/apple/mediaservices/amskit/AMSKit;

    .line 114
    .line 115
    .line 116
    move-result-object v10

    .line 117
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;

    .line 118
    .line 119
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->access$getBundleInfo$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;)Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 120
    .line 121
    .line 122
    move-result-object v11

    .line 123
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->$listener:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;

    .line 124
    .line 125
    new-instance v14, Lcom/apple/mediaservices/amskit/network/b;

    .line 126
    .line 127
    invoke-direct {v14, v1}, Lcom/apple/mediaservices/amskit/network/b;-><init>(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;)V

    .line 128
    .line 129
    .line 130
    invoke-direct/range {v9 .. v14}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;)V

    .line 131
    .line 132
    .line 133
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->this$0:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;

    .line 134
    .line 135
    iput v2, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;->label:I

    .line 136
    .line 137
    invoke-virtual {v1, v9, p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->enqueueEvent(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    if-ne p0, v0, :cond_5

    .line 142
    .line 143
    :goto_1
    return-object v0

    .line 144
    :cond_5
    :goto_2
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 145
    .line 146
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->exceptionOrNull()Lcom/apple/mediaservices/amskit/AMSException;

    .line 147
    .line 148
    .line 149
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0

    .line 152
    :cond_6
    instance-of p0, v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 153
    .line 154
    if-eqz p0, :cond_7

    .line 155
    .line 156
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 157
    .line 158
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 159
    .line 160
    .line 161
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 162
    .line 163
    return-object p0

    .line 164
    :cond_7
    new-instance p0, Lai/n;

    .line 165
    .line 166
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 167
    .line 168
    .line 169
    throw p0
.end method
