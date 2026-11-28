.class public final Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;
.super Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0017\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;",
        "Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;",
        "provider",
        "<init>",
        "(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;)V",
        "Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;",
        "getAppIntegrityToken",
        "()Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;",
        "getProvider",
        "()Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;",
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
.field private final provider:Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;)V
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;->scope:LNj/G;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;->provider:Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public getAppIntegrityToken()Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;->scope:LNj/G;

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v2, p0, v0, v3}, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor$getAppIntegrityToken$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v0, v2}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v0, "takeTask(...)"

    .line 24
    .line 25
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public final getProvider()Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;->provider:Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/ExternalAppIntegrityProviderAdaptor;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method
