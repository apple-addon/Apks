.class public Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$Companion;,
        Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0016\u0018\u0000 +2\u00020\u0001:\u0002,+B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001e\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0097@\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010 R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\"R\u001a\u0010$\u001a\u00020#8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*\u00a8\u0006-"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;",
        "",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "bagService",
        "Landroid/content/Context;",
        "context",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "bundleInfo",
        "LNj/G;",
        "scope",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;LNj/G;)V",
        "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;",
        "listener",
        "LNj/r0;",
        "enqueueMetric",
        "(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;)LNj/r0;",
        "Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;",
        "loadURLMetricsEvent",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "enqueueEvent",
        "(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Ljk/e;",
        "call",
        "Ljk/p;",
        "create",
        "(Ljk/e;)Ljk/p;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "Landroid/content/Context;",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "LNj/G;",
        "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;",
        "metricsProvider",
        "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;",
        "getMetricsProvider",
        "()Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;",
        "Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;",
        "metricsSamplingProvider",
        "Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;",
        "Companion",
        "EventListenerAdaptor",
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


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$Companion;

.field public static final TAG:Ljava/lang/String; = "OKHTTPMetricsFactory"


# instance fields
.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field private final bagService:Lcom/apple/mediaservices/amskit/bag/BagService;

.field private final bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

.field private final context:Landroid/content/Context;

.field private final metricsProvider:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;

.field private final metricsSamplingProvider:Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;

.field private final scope:LNj/G;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->Companion:Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;LNj/G;)V
    .locals 1

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bagService"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->bagService:Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 4
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->context:Landroid/content/Context;

    .line 5
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 6
    iput-object p5, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->scope:LNj/G;

    .line 7
    new-instance p2, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;

    invoke-direct {p2, p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;)V

    iput-object p2, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->metricsProvider:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;

    .line 8
    new-instance p2, Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;

    invoke-direct {p2, p1}, Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;)V

    iput-object p2, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->metricsSamplingProvider:Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;LNj/G;ILkotlin/jvm/internal/g;)V
    .locals 6

    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_0

    .line 9
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    move-result-object p4

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p6, 0x10

    if-eqz p4, :cond_1

    .line 10
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getScope$AMSKit_fullRelease()LNj/G;

    move-result-object p5

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p5

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;LNj/G;)V

    return-void
.end method

.method public static final synthetic access$enqueueMetric(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;)LNj/r0;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->enqueueMetric(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;)LNj/r0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getAmsKit$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;)Lcom/apple/mediaservices/amskit/AMSKit;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getBagService$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;)Lcom/apple/mediaservices/amskit/bag/BagService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->bagService:Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getBundleInfo$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;)Lcom/apple/mediaservices/amskit/AndroidBundleInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->bundleInfo:Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getContext$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMetricsSamplingProvider$p(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;)Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->metricsSamplingProvider:Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic enqueueEvent$suspendImpl(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;",
            "Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->metricsProvider:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;->enqueueEvent(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final enqueueMetric(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;)LNj/r0;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->scope:LNj/G;

    .line 2
    .line 3
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 4
    .line 5
    sget-object v1, LXj/b;->b:LXj/b;

    .line 6
    .line 7
    new-instance v2, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$enqueueMetric$1;-><init>(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x2

    .line 14
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method


# virtual methods
.method public create(Ljk/e;)Ljk/p;
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;

    .line 7
    .line 8
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, p1, v1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;-><init>(Ljk/e;Ljava/lang/ref/WeakReference;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public enqueueEvent(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->enqueueEvent$suspendImpl(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getMetricsProvider()Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;->metricsProvider:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;

    .line 2
    .line 3
    return-object p0
.end method
