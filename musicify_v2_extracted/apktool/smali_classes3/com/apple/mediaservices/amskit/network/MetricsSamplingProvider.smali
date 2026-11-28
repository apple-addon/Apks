.class public final Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000cR\u0016\u0010\u0006\u001a\n \u0008*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;",
        "",
        "amskit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;)V",
        "impl",
        "Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;",
        "kotlin.jvm.PlatformType",
        "shouldSendMetrics",
        "",
        "config",
        "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;",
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
.field private final impl:Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;)V
    .locals 1

    .line 1
    const-string v0, "amskit"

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
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSamplingProvider$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;->impl:Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final shouldSendMetrics(Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;)Z
    .locals 1

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;->impl:Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;->getConfig$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;->shouldSendMetrics(Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method
