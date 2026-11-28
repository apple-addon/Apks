.class public final Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;
.super Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\t\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00082\u0008\u0008\u0001\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0001\u0010\r\u001a\u00020\u000cH\u0017\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000cH\u0017\u00a2\u0006\u0004\u0008\u000f\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;",
        "Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;",
        "provider",
        "<init>",
        "(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;)V",
        "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;",
        "data",
        "Lcom/apple/mediaservices/amskit/bindings/IBag;",
        "bag",
        "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;",
        "bundleInfoWrapper",
        "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;",
        "sign",
        "(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;",
        "",
        "reason",
        "(ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;",
        "getProvider",
        "()Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;",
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
.field private final provider:Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;

.field private final scope:LNj/G;


# direct methods
.method public constructor <init>(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;)V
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;->scope:LNj/G;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;->provider:Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final getProvider()Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;->provider:Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public sign(ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;
    .locals 8

    const-string v0, "bag"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfoWrapper"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;

    move-result-object v6

    .line 5
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;->scope:LNj/G;

    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$2;

    const/4 v7, 0x0

    move-object v3, p0

    move v4, p1

    move-object v5, p2

    move-object v2, p3

    invoke-direct/range {v1 .. v7}, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$2;-><init>(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;Lkotlin/coroutines/Continuation;)V

    invoke-static {v0, v6, v1}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 6
    invoke-virtual {v6}, Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;

    move-result-object p0

    const-string p1, "takeTask(...)"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public sign(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;
    .locals 8
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IBag;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bag"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfoWrapper"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;->make()Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;

    move-result-object v6

    .line 2
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;->scope:LNj/G;

    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;

    const/4 v7, 0x0

    move-object v3, p0

    move-object v4, p1

    move-object v5, p2

    move-object v2, p3

    invoke-direct/range {v1 .. v7}, Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor$sign$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;Lkotlin/coroutines/Continuation;)V

    invoke-static {v0, v6, v1}, Lcom/apple/mediaservices/amskit/bindings/TaskKt;->launchCatching(LNj/G;Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;Loi/p;)V

    .line 3
    invoke-virtual {v6}, Lcom/apple/mediaservices/amskit/bindings/DataBufferTask$Completable;->takeTask()Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;

    move-result-object p0

    const-string p1, "takeTask(...)"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method
