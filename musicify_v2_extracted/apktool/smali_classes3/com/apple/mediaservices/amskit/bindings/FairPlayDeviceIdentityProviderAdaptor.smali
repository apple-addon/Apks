.class public final Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;
.super Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;",
        "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;",
        "provider",
        "<init>",
        "(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;)V",
        "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;",
        "data",
        "Lcom/apple/mediaservices/amskit/bindings/IBag;",
        "bag",
        "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;",
        "bundleInfoWrapper",
        "",
        "type",
        "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;",
        "sign",
        "(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;B)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;",
        "getProvider",
        "()Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;",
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
.field private final provider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;)V
    .locals 1

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "provider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;->scope:LNj/G;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;->provider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final getProvider()Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;->provider:Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public sign(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;B)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;
    .locals 9

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bag"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "bundleInfoWrapper"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;

    .line 17
    .line 18
    .line 19
    move-result-object v7

    .line 20
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;->scope:LNj/G;

    .line 21
    .line 22
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;

    .line 26
    .line 27
    const/4 v8, 0x0

    .line 28
    move-object v3, p0

    .line 29
    move-object v4, p1

    .line 30
    move-object v5, p2

    .line 31
    move-object v6, p3

    .line 32
    move v2, p4

    .line 33
    invoke-direct/range {v1 .. v8}, Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor$sign$1;-><init>(BLcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0, v7, v1}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const-string p1, "takeTask(...)"

    .line 44
    .line 45
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-object p0
.end method
