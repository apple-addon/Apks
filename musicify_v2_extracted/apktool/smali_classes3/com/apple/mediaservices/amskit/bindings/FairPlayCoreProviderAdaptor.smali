.class public final Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderAdaptor;
.super Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0008\u0010\u0008\u001a\u00020\tH\u0017R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderAdaptor;",
        "Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;",
        "provider",
        "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;)V",
        "getProvider",
        "()Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;",
        "getDeviceType",
        "Lcom/apple/mediaservices/amskit/bindings/ExpectedInteger;",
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
.field private final provider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;)V
    .locals 1

    .line 1
    const-string v0, "provider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderAdaptor;->provider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getDeviceType()Lcom/apple/mediaservices/amskit/bindings/ExpectedInteger;
    .locals 2

    .line 1
    :try_start_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderAdaptor;->provider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;->getDeviceType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedInteger;

    .line 8
    .line 9
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedInteger;-><init>(Ljava/lang/Integer;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedInteger;

    .line 19
    .line 20
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 21
    .line 22
    invoke-virtual {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedInteger;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public final getProvider()Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderAdaptor;->provider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;

    .line 2
    .line 3
    return-object p0
.end method
