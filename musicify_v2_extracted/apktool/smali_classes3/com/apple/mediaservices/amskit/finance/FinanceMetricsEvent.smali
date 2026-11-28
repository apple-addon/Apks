.class public final Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;
.super Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u0015\u0008\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B!\u0008\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0005\u0010\rJ\u0017\u0010\u0016\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00180\u0017H\u0010\u00a2\u0006\u0002\u0008\u0019R\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000fR(\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;",
        "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;",
        "Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEventBinding;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;)V",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "topic",
        "",
        "bundleInfo",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;",
        "value",
        "targetId",
        "getTargetId",
        "()Ljava/lang/String;",
        "setTargetId",
        "(Ljava/lang/String;)V",
        "takeValue",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;",
        "takeValue$AMSKit_fullRelease",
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
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V
    .locals 2

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "topic"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    move-result-object p1

    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    invoke-virtual {v1, p3}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->invoke(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    move-result-object p3

    invoke-direct {v0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;-><init>(Lcom/apple/mediaservices/amskit/bindings/Session;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;-><init>(Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;

    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;-><init>(Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;-><init>(Lcom/apple/mediaservices/amskit/bindings/EventUPtr;)V

    .line 2
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;->internal:Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;

    return-void
.end method


# virtual methods
.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;->internal:Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTargetId()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final setTargetId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;->internal:Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;->withTargetId(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public takeValue$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/bindings/EventUPtr<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v0, "FinanceMetricsEvent cannot be enqueued directly"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
