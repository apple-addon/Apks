.class public final Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;
.super Lcom/apple/mediaservices/amskit/bindings/EventUPtr;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/EventUPtr;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "FinanceMetricsEventValueType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr<",
        "Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u0008\u001a\u00020\u0002H\u0016R\u0014\u0010\u0003\u001a\u00020\u0002X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;",
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;",
        "Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;",
        "internal",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;",
        "get",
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
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr;-><init>(Lkotlin/jvm/internal/g;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;->internal:Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public get()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;->internal:Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;

    return-object p0
.end method

.method public bridge synthetic get()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;->get()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;

    move-result-object p0

    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$FinanceMetricsEventValueType;->internal:Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;

    .line 2
    .line 3
    return-object p0
.end method
